package com.supergerman.fluency

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.supergerman.fluency.ui.screens.*
import com.supergerman.fluency.ui.theme.DarkBackground
import com.supergerman.fluency.util.SpeechRecognizerManager
import com.supergerman.fluency.util.TtsManager
import com.supergerman.fluency.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()
    private lateinit var ttsManager: TtsManager
    private var speechRecognizerManager: SpeechRecognizerManager? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        ttsManager = TtsManager(this)

        setContent {
            val navController = rememberNavController()
            val userStats by viewModel.userStats.collectAsState()
            val dueRecords by viewModel.dueSrsRecords.collectAsState()
            val vocabList by viewModel.allVocab.collectAsState()
            val nvvList by viewModel.allNvv.collectAsState()
            val verbPrepList by viewModel.allVerbPrep.collectAsState()
            val conversationalList by viewModel.allConversational.collectAsState()
            val grammarList by viewModel.allGrammar.collectAsState()

            var spokenTextResult by remember { mutableStateOf("") }
            var speechScore by remember { mutableStateOf(0) }

            val permissionLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.RequestPermission()
            ) { isGranted ->
                if (isGranted) {
                    speechRecognizerManager = SpeechRecognizerManager(
                        context = this,
                        onResultCallback = { text, score ->
                            spokenTextResult = text
                            speechScore = score
                            if (score >= 80) viewModel.addXp(20)
                        },
                        onErrorCallback = { err -> spokenTextResult = err }
                    )
                }
            }

            LaunchedEffect(Unit) {
                if (ContextCompat.checkSelfPermission(this@MainActivity, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
                    permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                } else {
                    speechRecognizerManager = SpeechRecognizerManager(
                        context = this@MainActivity,
                        onResultCallback = { text, score ->
                            spokenTextResult = text
                            speechScore = score
                            if (score >= 80) viewModel.addXp(20)
                        },
                        onErrorCallback = { err -> spokenTextResult = err }
                    )
                }
            }

            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = DarkBackground) {
                    NavHost(navController = navController, startDestination = "learning_path") {
                        composable("learning_path") {
                            LearningPathScreen(
                                userStats = userStats,
                                onLaunchNodeMode = { nodeType ->
                                    when (nodeType) {
                                        "GRAMMAR" -> navController.navigate("grammar")
                                        "NVV" -> navController.navigate("nvv_cloze")
                                        "VERB_PREP" -> navController.navigate("verb_prep")
                                        "SPOKEN" -> navController.navigate("conversational")
                                        "SYNTAX" -> navController.navigate("syntax_builder")
                                        "MATCHER" -> navController.navigate("matching")
                                        else -> navController.navigate("srs_review")
                                    }
                                },
                                onNavigate = { route -> navController.navigate(route) }
                            )
                        }

                        composable("home") {
                            HomeScreen(
                                userStats = userStats,
                                dueSrsCount = dueRecords.size,
                                totalVocabCount = vocabList.size,
                                totalNvvCount = nvvList.size,
                                onNavigate = { route -> navController.navigate(route) }
                            )
                        }

                        composable("grammar") {
                            GrammarScreen(
                                grammarList = grammarList,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("syntax_builder") {
                            SyntaxBuilderScreen(
                                onRewardXp = { xp -> viewModel.addXp(xp) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("conversational") {
                            ConversationalScreen(
                                conversationalList = conversationalList,
                                onSpeak = { text -> ttsManager.speak(text) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("verb_prep") {
                            VerbPrepScreen(
                                verbPrepList = verbPrepList,
                                onRewardXp = { xp -> viewModel.addXp(xp) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("srs_review") {
                            SrsReviewScreen(
                                dueRecords = dueRecords,
                                vocabList = vocabList,
                                nvvList = nvvList,
                                onSpeak = { text -> ttsManager.speak(text) },
                                onGrade = { itemId, score -> viewModel.submitSrsGrade(itemId, score) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("matching") {
                            NvvMatchingScreen(
                                nvvList = nvvList,
                                onRewardXp = { xp -> viewModel.addXp(xp) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("nvv_cloze") {
                            NvvClozeScreen(
                                nvvList = nvvList,
                                onRewardXp = { xp -> viewModel.addXp(xp) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("speaking") {
                            SpeakingScreen(
                                onSpeakTts = { text -> ttsManager.speak(text) },
                                onStartMicListening = { target -> speechRecognizerManager?.startListening(target) },
                                spokenResult = spokenTextResult,
                                score = speechScore,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("corpus_search") {
                            CorpusSearchScreen(
                                vocabList = vocabList,
                                nvvList = nvvList,
                                onSpeak = { text -> ttsManager.speak(text) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("gamification") {
                            GamificationScreen(
                                userStats = userStats,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        ttsManager.shutdown()
        speechRecognizerManager?.destroy()
    }
}
