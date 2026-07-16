package com.supergerman.fluency.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.supergerman.fluency.data.entities.UserStatsEntity
import com.supergerman.fluency.ui.components.MascotBanner
import com.supergerman.fluency.ui.components.MascotInfo
import com.supergerman.fluency.ui.theme.*

data class PathNodeDisplay(
    val id: String,
    val title: String,
    val type: String,
    val status: String, // "COMPLETED", "UNLOCKED", "LOCKED"
    val offsetX: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearningPathScreen(
    userStats: UserStatsEntity,
    onLaunchNodeMode: (String) -> Unit,
    onNavigate: (String) -> Unit
) {
    var selectedSection by remember { mutableStateOf("A1-A2") }

    val sampleNodes = remember(selectedSection) {
        when (selectedSection) {
            "A1-A2" -> listOf(
                PathNodeDisplay("n1", "4 Cases Basics", "GRAMMAR", "COMPLETED", 0),
                PathNodeDisplay("n2", "Der/Die/Das Color Drill", "VOCAB", "COMPLETED", 40),
                PathNodeDisplay("n3", "Wechselpräpositionen", "CLOZE", "UNLOCKED", -30),
                PathNodeDisplay("n4", "Unit 1 Trophy Test", "CHEST", "LOCKED", 0)
            )
            "B1" -> listOf(
                PathNodeDisplay("n2_1", "Decision & Responsibility Pairs", "NVV", "UNLOCKED", -20),
                PathNodeDisplay("n2_2", "NVV Matcher Matrix", "MATCHER", "LOCKED", 30),
                PathNodeDisplay("n2_3", "Modal Particles (halt, eben)", "SPOKEN", "LOCKED", -30),
                PathNodeDisplay("n2_4", "B1 Master Crown", "CHEST", "LOCKED", 0)
            )
            "B2" -> listOf(
                PathNodeDisplay("n3_1", "Verbs with 'auf + Akk'", "VERB_PREP", "UNLOCKED", 25),
                PathNodeDisplay("n3_2", "TeKaMoLo Word Order", "SYNTAX", "LOCKED", -35),
                PathNodeDisplay("n3_3", "Nebensätze & Conjunctions", "GRAMMAR", "LOCKED", 20),
                PathNodeDisplay("n3_4", "B2 Fluency Crown", "CHEST", "LOCKED", 0)
            )
            else -> listOf(
                PathNodeDisplay("n4_1", "C1 Academic Lexicon", "NVV", "UNLOCKED", -20),
                PathNodeDisplay("n4_2", "Passiversatzformen & K I", "GRAMMAR", "LOCKED", 35),
                PathNodeDisplay("n4_3", "Komposita Root Trees", "DECONSTRUCT", "LOCKED", -20),
                PathNodeDisplay("n4_4", "C1 Grand Crown", "CHEST", "LOCKED", 0)
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🐧 SuperGerman Tree", fontWeight = FontWeight.Bold, color = TextWhite, fontSize = 16.sp) },
                actions = {
                    Surface(
                        color = Color(0xFF1E293B),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("⚡ ${userStats.xp} XP", fontWeight = FontWeight.Bold, color = GermanGold, fontSize = 12.sp)
                        }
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
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Section Pills (A1-A2, B1, B2, C1)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf("A1-A2", "B1", "B2", "C1").forEach { lvl ->
                    FilterChip(
                        selected = selectedSection == lvl,
                        onClick = { selectedSection = lvl },
                        label = { Text(lvl, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFF58CC02),
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            // Fritz the Penguin Mascot Dialogue Banner
            MascotBanner(
                mascot = MascotInfo("🐧", "Fritz the Penguin", "App Emblem & German Coach"),
                speechText = "Willkommen! Let's conquer $selectedSection German vocabulary and practice speaking together!"
            )

            // Winding Path Road
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                itemsIndexed(sampleNodes) { _, node ->
                    SteppingStoneNode(
                        node = node,
                        onClick = {
                            if (node.status != "LOCKED") {
                                onLaunchNodeMode(node.type)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun SteppingStoneNode(
    node: PathNodeDisplay,
    onClick: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (node.status == "UNLOCKED") 1.08f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.offset(x = node.offsetX.dp)
    ) {
        if (node.status == "UNLOCKED") {
            Surface(
                color = GermanGold,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.offset(y = (-6).dp)
            ) {
                Text("START", color = Color.Black, fontWeight = FontWeight.Black, fontSize = 9.sp, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
            }
        }

        Surface(
            onClick = onClick,
            shape = CircleShape,
            color = when(node.status) {
                "COMPLETED" -> GermanGold
                "UNLOCKED" -> Color(0xFF58CC02)
                else -> Color(0xFF1E293B)
            },
            border = androidx.compose.foundation.BorderStroke(
                width = 3.dp,
                color = when(node.status) {
                    "COMPLETED" -> Color(0xFFD97706)
                    "UNLOCKED" -> Color(0xFF3B8200)
                    else -> Color(0xFF0F172A)
                }
            ),
            modifier = Modifier
                .size(72.dp)
                .scale(pulseScale)
        ) {
            Box(contentAlignment = Alignment.Center) {
                when {
                    node.status == "COMPLETED" -> Icon(Icons.Default.Star, contentDescription = null, tint = Color.White, modifier = Modifier.size(32.dp))
                    node.type == "CHEST" -> Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = Color.White, modifier = Modifier.size(32.dp))
                    node.status == "UNLOCKED" -> Text("🐧", fontSize = 30.sp)
                    else -> Icon(Icons.Default.Lock, contentDescription = null, tint = Color(0xFF64748B), modifier = Modifier.size(28.dp))
                }
            }
        }

        Surface(
            color = Color(0xEE0F172A),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.padding(top = 4.dp)
        ) {
            Text(node.title, fontWeight = FontWeight.Bold, fontSize = 10.sp, color = TextWhite, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
        }
    }
}
