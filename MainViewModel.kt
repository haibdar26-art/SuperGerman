package com.supergerman.fluency.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.supergerman.fluency.data.db.AppDatabase
import com.supergerman.fluency.data.entities.ConversationalEntity
import com.supergerman.fluency.data.entities.GrammarEntity
import com.supergerman.fluency.data.entities.NvvEntity
import com.supergerman.fluency.data.entities.SrsRecordEntity
import com.supergerman.fluency.data.entities.UserStatsEntity
import com.supergerman.fluency.data.entities.VerbPrepEntity
import com.supergerman.fluency.data.entities.VocabEntity
import com.supergerman.fluency.domain.srs.Sm2Algorithm
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.io.InputStreamReader

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val vocabDao = db.vocabDao()
    private val nvvDao = db.nvvDao()
    private val verbPrepDao = db.verbPrepDao()
    private val conversationalDao = db.conversationalDao()
    private val grammarDao = db.grammarDao()
    private val srsDao = db.srsDao()

    val userStats: StateFlow<UserStatsEntity> = srsDao.getUserStats()
        .map { it ?: UserStatsEntity() }
        .stateIn(viewModelScope, SharingStarted.Lazily, UserStatsEntity())

    val allVocab: StateFlow<List<VocabEntity>> = vocabDao.getAllVocab()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val allNvv: StateFlow<List<NvvEntity>> = nvvDao.getAllNvv()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val allVerbPrep: StateFlow<List<VerbPrepEntity>> = verbPrepDao.getAllVerbPreps()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val allConversational: StateFlow<List<ConversationalEntity>> = conversationalDao.getAllConversational()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val allGrammar: StateFlow<List<GrammarEntity>> = grammarDao.getAllGrammar()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val dueSrsRecords: StateFlow<List<SrsRecordEntity>> = srsDao.getDueItems(System.currentTimeMillis())
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    init {
        autoUnpackMasterAssetsOnFirstLaunch()
    }

    /**
     * Unpacks 100% pre-bundled master_database.json from Android app assets directly
     * into Room SQLite DB on first launch with ZERO user intervention required!
     */
    private fun autoUnpackMasterAssetsOnFirstLaunch() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                if (vocabDao.getCount() == 0) {
                    val assetManager = getApplication<Application>().assets
                    val inputStream = assetManager.open("master_database.json")
                    val reader = InputStreamReader(inputStream)

                    val gson = Gson()
                    val mapType = object : TypeToken<Map<String, Any>>() {}.type
                    val data: Map<String, Any> = gson.fromJson(reader, mapType)

                    val vocabJson = gson.toJson(data["vocabulary"])
                    val nvvJson = gson.toJson(data["nvv"])
                    val verbPrepJson = gson.toJson(data["verbenMitPraepositionen"])
                    val conversationalJson = gson.toJson(data["conversationalSpoken"])
                    val grammarJson = gson.toJson(data["grammarTopics"])

                    val vocabList: List<VocabEntity> = gson.fromJson(vocabJson, object : TypeToken<List<VocabEntity>>() {}.type) ?: emptyList()
                    val nvvList: List<NvvEntity> = gson.fromJson(nvvJson, object : TypeToken<List<NvvEntity>>() {}.type) ?: emptyList()
                    val verbPrepList: List<VerbPrepEntity> = gson.fromJson(verbPrepJson, object : TypeToken<List<VerbPrepEntity>>() {}.type) ?: emptyList()
                    val conversationalList: List<ConversationalEntity> = gson.fromJson(conversationalJson, object : TypeToken<List<ConversationalEntity>>() {}.type) ?: emptyList()
                    val grammarList: List<GrammarEntity> = gson.fromJson(grammarJson, object : TypeToken<List<GrammarEntity>>() {}.type) ?: emptyList()

                    vocabDao.insertBatch(vocabList)
                    nvvDao.insertBatch(nvvList)
                    verbPrepDao.insertBatch(verbPrepList)
                    conversationalDao.insertBatch(conversationalList)
                    grammarDao.insertBatch(grammarList)

                    vocabList.forEach { srsDao.upsertSrsRecord(SrsRecordEntity(itemId = it.id, itemType = "VOCAB")) }
                    nvvList.forEach { srsDao.upsertSrsRecord(SrsRecordEntity(itemId = it.id, itemType = "NVV")) }
                    verbPrepList.forEach { srsDao.upsertSrsRecord(SrsRecordEntity(itemId = it.id, itemType = "VERB_PREP")) }
                    conversationalList.forEach { srsDao.upsertSrsRecord(SrsRecordEntity(itemId = it.id, itemType = "CONVERSATIONAL")) }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun submitSrsGrade(itemId: String, qualityScore: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val existing = srsDao.getSrsRecord(itemId) ?: SrsRecordEntity(itemId = itemId, itemType = "VOCAB")
            val updated = Sm2Algorithm.calculateNextState(existing, qualityScore)
            srsDao.upsertSrsRecord(updated)

            if (qualityScore >= 3) {
                addXp(10)
            }
        }
    }

    fun addXp(amount: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val current = userStats.value
            val newXp = current.xp + amount
            val newDailyXp = current.dailyXpProgress + amount
            srsDao.saveUserStats(current.copy(xp = newXp, dailyXpProgress = newDailyXp))
        }
    }
}
