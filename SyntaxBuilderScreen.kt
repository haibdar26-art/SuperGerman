package com.supergerman.fluency.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import com.supergerman.fluency.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SyntaxBuilderScreen(
    onRewardXp: (Int) -> Unit,
    onBack: () -> Unit
) {
    val sampleWords = remember {
        listOf("Er", "ist", "gestern", "wegen des Regens", "mit dem Bus", "nach Hause", "gefahren")
    }

    var assembledWords by remember { mutableStateOf<List<String>>(emptyList()) }
    var remainingWords by remember { mutableStateOf(sampleWords.shuffled()) }
    var feedbackMsg by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TeKaMoLo Syntax & Word Order", color = TextWhite) },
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
            Surface(
                color = CardBackground,
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF14B8A6))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("📐 TeKaMoLo Rule", fontWeight = FontWeight.ExtraBold, color = Color(0xFF14B8A6), fontSize = 14.sp)
                    Text("Temporal ➔ Kausal ➔ Modal ➔ Lokal", fontSize = 12.sp, color = TextMuted)
                }
            }

            Text("Constructed German Sentence:", fontWeight = FontWeight.Bold, color = TextWhite, fontSize = 13.sp)

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .minHeightIn(min = 80.dp),
                color = Color(0xFF0F172A),
                shape = RoundedCornerShape(14.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF334155))
            ) {
                Box(modifier = Modifier.padding(12.dp), contentAlignment = Alignment.CenterStart) {
                    Text(
                        text = if (assembledWords.isEmpty()) "Tap words below to arrange sentence..." else assembledWords.joinToString(" "),
                        fontWeight = FontWeight.Bold,
                        color = if (assembledWords.isEmpty()) TextMuted else GermanGold,
                        fontSize = 15.sp
                    )
                }
            }

            Text("Available Word Blocks:", fontWeight = FontWeight.Bold, color = TextWhite, fontSize = 13.sp)

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                remainingWords.chunked(3).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { word ->
                            Surface(
                                modifier = Modifier.clickable {
                                    assembledWords = assembledWords + word
                                    remainingWords = remainingWords - word
                                },
                                color = CardBackground,
                                shape = RoundedCornerShape(10.dp),
                                border = androidx.compose.foundation.BorderStroke(1.dp, PrimaryBlue)
                            ) {
                                Text(
                                    text = word,
                                    color = TextWhite,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }
            }

            Button(
                onClick = {
                    val correct = "Er ist gestern wegen des Regens mit dem Bus nach Hause gefahren"
                    if (assembledWords.joinToString(" ") == correct) {
                        feedbackMsg = "✅ Perfect TeKaMoLo Word Order! (+20 XP)"
                        onRewardXp(20)
                    } else {
                        feedbackMsg = "❌ Incorrect Order. Rule: Temporal ➔ Kausal ➔ Modal ➔ Lokal!"
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF14B8A6))
            ) {
                Text("Verify Sentence Order")
            }

            Button(
                onClick = {
                    assembledWords = emptyList()
                    remainingWords = sampleWords.shuffled()
                    feedbackMsg = null
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF334155))
            ) {
                Text("Reset Blocks")
            }

            feedbackMsg?.let { msg ->
                Text(msg, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = LevelC1LightPurple)
            }
        }
    }
}
