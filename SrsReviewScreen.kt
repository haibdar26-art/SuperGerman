package com.supergerman.fluency.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.supergerman.fluency.data.entities.NvvEntity
import com.supergerman.fluency.data.entities.SrsRecordEntity
import com.supergerman.fluency.data.entities.VocabEntity
import com.supergerman.fluency.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SrsReviewScreen(
    dueRecords: List<SrsRecordEntity>,
    vocabList: List<VocabEntity>,
    nvvList: List<NvvEntity>,
    onSpeak: (String) -> Unit,
    onGrade: (itemId: String, score: Int) -> Unit,
    onBack: () -> Unit
) {
    var currentIndex by remember { mutableStateOf(0) }
    var isRevealed by remember { mutableStateOf(false) }
    var userActiveTyping by remember { mutableStateOf("") }

    val currentRecord = dueRecords.getOrNull(currentIndex)
    val currentVocab = vocabList.find { it.id == currentRecord?.itemId }
    val currentNvv = nvvList.find { it.id == currentRecord?.itemId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Active Recall Spaced Repetition", color = TextWhite) },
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
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (currentRecord == null) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("🎉 100% Session Retention Target Reached!", color = AccentGreen, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
            } else {
                Text("Item ${currentIndex + 1} of ${dueRecords.size}", color = TextMuted, fontSize = 12.sp)

                val germanText = currentVocab?.word ?: currentNvv?.fullExpression ?: "German Phrase"
                val level = currentVocab?.cefrLevel ?: currentNvv?.cefrLevel ?: "B1"
                val transEn = currentVocab?.translationEn ?: currentNvv?.translationEn ?: ""
                val transFr = currentVocab?.translationFr ?: currentNvv?.translationFr ?: ""
                val exampleDe = currentVocab?.exampleDe ?: currentNvv?.exampleDe ?: ""
                val interferenceWarning = currentVocab?.minimalPairWarning

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { isRevealed = true },
                    color = CardBackground,
                    shape = RoundedCornerShape(20.dp),
                    border = androidx.compose.foundation.BorderStroke(2.dp, AccentGreen)
                ) {
                    Column(
                        modifier = Modifier
                            .padding(20.dp)
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(level, color = PrimaryBlue, fontWeight = FontWeight.Bold, fontSize = 12.sp)

                        Text(germanText, fontWeight = FontWeight.ExtraBold, fontSize = 24.sp, color = GermanGold)

                        IconButton(onClick = { onSpeak(germanText) }) {
                            Icon(Icons.Default.VolumeUp, contentDescription = "Listen", tint = TextWhite)
                        }

                        interferenceWarning?.let { warning ->
                            Surface(color = Color(0x22F59E0B), shape = RoundedCornerShape(8.dp)) {
                                Text(warning, color = Color(0xFFF59E0B), fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(6.dp))
                            }
                        }

                        if (!isRevealed) {
                            Text("Tap card to check output", color = TextMuted, fontSize = 12.sp)
                        }

                        AnimatedVisibility(visible = isRevealed) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text("🇬🇧 $transEn", color = AccentGreen, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Text("🇫🇷 $transFr", color = Color(0xFF60A5FA), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Text("\"$exampleDe\"", color = TextMuted, fontSize = 12.sp, textAlign = TextAlign.Center)
                            }
                        }
                    }
                }

                if (isRevealed) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                onGrade(currentRecord.itemId, 0)
                                isRevealed = false
                                currentIndex++
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444)),
                            modifier = Modifier.weight(1f)
                        ) { Text("Again") }

                        Button(
                            onClick = {
                                onGrade(currentRecord.itemId, 2)
                                isRevealed = false
                                currentIndex++
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF59E0B)),
                            modifier = Modifier.weight(1f)
                        ) { Text("Hard") }

                        Button(
                            onClick = {
                                onGrade(currentRecord.itemId, 4)
                                isRevealed = false
                                currentIndex++
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                            modifier = Modifier.weight(1f)
                        ) { Text("Good") }

                        Button(
                            onClick = {
                                onGrade(currentRecord.itemId, 5)
                                isRevealed = false
                                currentIndex++
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = AccentGreen),
                            modifier = Modifier.weight(1f)
                        ) { Text("Easy") }
                    }
                }
            }
        }
    }
}
