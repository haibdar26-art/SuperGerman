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
import com.supergerman.fluency.data.entities.NvvEntity
import com.supergerman.fluency.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NvvClozeScreen(
    nvvList: List<NvvEntity>,
    onRewardXp: (Int) -> Unit,
    onBack: () -> Unit
) {
    var currentIndex by remember { mutableStateOf(0) }
    var userAns by remember { mutableStateOf("") }
    var feedbackMsg by remember { mutableStateOf<String?>(null) }
    var isCorrect by remember { mutableStateOf(false) }

    val currentNvv = nvvList.getOrNull(currentIndex)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nomen-Verb Collocation Cloze", color = TextWhite) },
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
            if (currentNvv == null) {
                Text("No NVV items available. Import additional datasets!", color = TextMuted)
            } else {
                Card(
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Fill in the missing noun/verb:", color = TextMuted, fontSize = 12.sp)

                        Text(currentNvv.clozeSentenceDe, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextWhite)

                        Text("Meaning: ${currentNvv.translationEn} (fr: ${currentNvv.translationFr})", fontSize = 13.sp, color = GermanGold)

                        OutlinedTextField(
                            value = userAns,
                            onValueChange = { userAns = it },
                            label = { Text("Type missing word") },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PrimaryBlue)
                        )

                        Button(
                            onClick = {
                                if (userAns.trim().equals(currentNvv.clozeTargetWord.trim(), ignoreCase = true)) {
                                    feedbackMsg = "✅ Excellent! Correct Collocation (+15 XP)"
                                    isCorrect = true
                                    onRewardXp(15)
                                } else {
                                    feedbackMsg = "❌ Correct word: \"${currentNvv.clozeTargetWord}\""
                                    isCorrect = false
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                        ) {
                            Text("Check Answer")
                        }

                        feedbackMsg?.let { msg ->
                            Text(
                                msg,
                                color = if (isCorrect) AccentGreen else Color(0xFFEF4444),
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }

                        Button(
                            onClick = {
                                currentIndex = (currentIndex + 1) % nvvList.size
                                userAns = ""
                                feedbackMsg = null
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF334155))
                        ) {
                            Text("Next Item")
                        }
                    }
                }
            }
        }
    }
}
