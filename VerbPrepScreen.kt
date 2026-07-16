package com.supergerman.fluency.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.supergerman.fluency.data.entities.VerbPrepEntity
import com.supergerman.fluency.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerbPrepScreen(
    verbPrepList: List<VerbPrepEntity>,
    onRewardXp: (Int) -> Unit,
    onBack: () -> Unit
) {
    var currentIndex by remember { mutableStateOf(0) }
    var userPrep by remember { mutableStateOf("") }
    var feedbackMsg by remember { mutableStateOf<String?>(null) }
    var isCorrect by remember { mutableStateOf(false) }

    val currentItem = verbPrepList.getOrNull(currentIndex)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Verben mit Präpositionen", color = TextWhite) },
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (currentItem == null) {
                Text("No preposition verbs loaded. Use batch importer!", color = TextMuted)
            } else {
                Card(
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(color = Color(0xFFF97316), shape = RoundedCornerShape(8.dp)) {
                                Text(
                                    text = "${currentItem.cefrLevel} • ${currentItem.case}",
                                    color = Color.White,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                            Text(currentItem.topicTag ?: "Daily Life", fontSize = 11.sp, color = TextMuted)
                        }

                        Text(
                            text = currentItem.verb,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp,
                            color = GermanGold
                        )

                        Text(
                            text = "🇬🇧 ${currentItem.translationEn} | 🇫🇷 ${currentItem.translationFr}",
                            fontSize = 12.sp,
                            color = TextWhite
                        )

                        Text(
                            text = currentItem.clozeSentenceDe,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = LevelC1LightPurple,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )

                        OutlinedTextField(
                            value = userPrep,
                            onValueChange = { userPrep = it },
                            label = { Text("Enter correct preposition (e.g. an, auf, mit)") },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color(0xFFF97316))
                        )

                        Button(
                            onClick = {
                                if (userPrep.trim().equals(currentItem.preposition.trim(), ignoreCase = true)) {
                                    feedbackMsg = "✅ Richtig! \"${currentItem.fullPhrase}\" (+15 XP)"
                                    isCorrect = true
                                    onRewardXp(15)
                                } else {
                                    feedbackMsg = "❌ Correct preposition: \"${currentItem.preposition}\" (${currentItem.case})"
                                    isCorrect = false
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF97316))
                        ) {
                            Text("Check Preposition")
                        }

                        feedbackMsg?.let { msg ->
                            Text(
                                msg,
                                color = if (isCorrect) AccentGreen else Color(0xFFEF4444),
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }

                        Button(
                            onClick = {
                                currentIndex = (currentIndex + 1) % verbPrepList.size
                                userPrep = ""
                                feedbackMsg = null
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF334155))
                        ) {
                            Text("Next Verb")
                        }
                    }
                }
            }
        }
    }
}
