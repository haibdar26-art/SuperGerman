package com.supergerman.fluency.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.supergerman.fluency.data.entities.NvvEntity
import com.supergerman.fluency.data.entities.VocabEntity
import com.supergerman.fluency.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CorpusSearchScreen(
    vocabList: List<VocabEntity>,
    nvvList: List<NvvEntity>,
    onSpeak: (String) -> Unit,
    onBack: () -> Unit
) {
    var query by remember { mutableStateOf("") }

    val filteredVocab = remember(query, vocabList) {
        if (query.isBlank()) vocabList else vocabList.filter {
            it.word.contains(query, ignoreCase = true) || it.translationEn.contains(query, ignoreCase = true) || it.translationFr.contains(query, ignoreCase = true)
        }
    }

    val filteredNvv = remember(query, nvvList) {
        if (query.isBlank()) nvvList else nvvList.filter {
            it.fullExpression.contains(query, ignoreCase = true) || it.translationEn.contains(query, ignoreCase = true) || it.translationFr.contains(query, ignoreCase = true)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Corpus Explorer (20k / 5k Scale)", color = TextWhite) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = TextWhite)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkBackground)
            )
        },
        containerColor = DarkBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Search word, NVV collocation, or translation...") },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PrimaryBlue)
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredVocab, key = { "v_${it.id}" }) { item ->
                    CorpusCard(
                        title = "${item.article ?: ""} ${item.word}".trim(),
                        level = item.cefrLevel,
                        transEn = item.translationEn,
                        transFr = item.translationFr,
                        example = item.exampleDe,
                        onSpeak = { onSpeak(item.word) }
                    )
                }

                items(filteredNvv, key = { "n_${it.id}" }) { item ->
                    CorpusCard(
                        title = item.fullExpression,
                        level = item.cefrLevel,
                        transEn = item.translationEn,
                        transFr = item.translationFr,
                        example = item.exampleDe,
                        onSpeak = { onSpeak(item.fullExpression) }
                    )
                }
            }
        }
    }
}

@Composable
fun CorpusCard(
    title: String,
    level: String,
    transEn: String,
    transFr: String,
    example: String,
    onSpeak: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(title, fontWeight = FontWeight.Bold, color = GermanGold, fontSize = 15.sp)
                    Surface(color = Color(0xFF0F172A), shape = RoundedCornerShape(6.dp)) {
                        Text(level, color = PrimaryBlue, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                    }
                }
                Text("🇬🇧 $transEn | 🇫🇷 $transFr", fontSize = 12.sp, color = TextMuted)
                Text("\"$example\"", fontSize = 11.sp, color = Color(0xFF64748B))
            }
            IconButton(onClick = onSpeak) {
                Icon(Icons.Default.VolumeUp, contentDescription = null, tint = TextWhite)
            }
        }
    }
}
