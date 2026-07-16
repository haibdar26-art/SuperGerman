package com.supergerman.fluency.ui.screens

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
import com.supergerman.fluency.data.entities.ConversationalEntity
import com.supergerman.fluency.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConversationalScreen(
    conversationalList: List<ConversationalEntity>,
    onSpeak: (String) -> Unit,
    onBack: () -> Unit
) {
    var currentIndex by remember { mutableStateOf(0) }
    val currentItem = conversationalList.getOrNull(currentIndex)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Conversational Spoken German & Modalpartikeln", color = TextWhite, fontSize = 15.sp) },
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
            if (currentItem == null) {
                Text("No spoken phrases loaded. Use batch importer!", color = TextMuted)
            } else {
                Text("Phrase ${currentIndex + 1} of ${conversationalList.size}", color = TextMuted, fontSize = 12.sp)

                Card(
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Surface(color = Color(0xFFEC4899), shape = RoundedCornerShape(8.dp)) {
                            Text(
                                text = "${currentItem.category} • ${currentItem.register} (${currentItem.cefrLevel})",
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }

                        Text(
                            text = currentItem.phrase,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp,
                            color = GermanGold,
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = "🇬🇧 ${currentItem.translationEn}\n🇫🇷 ${currentItem.translationFr}",
                            fontSize = 13.sp,
                            color = TextWhite,
                            textAlign = TextAlign.Center
                        )

                        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A))) {
                            Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "\"${currentItem.spokenExampleDe}\"",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = LevelC1LightPurple,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        Button(
                            onClick = { onSpeak("${currentItem.phrase}. ${currentItem.spokenExampleDe}") },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEC4899)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.VolumeUp, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("Listen Native Pronunciation")
                        }

                        Button(
                            onClick = { currentIndex = (currentIndex + 1) % conversationalList.size },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF334155)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Next Conversational Phrase ➔")
                        }
                    }
                }
            }
        }
    }
}
