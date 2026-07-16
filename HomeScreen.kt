package com.supergerman.fluency.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.supergerman.fluency.data.entities.UserStatsEntity
import com.supergerman.fluency.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    userStats: UserStatsEntity,
    dueSrsCount: Int,
    totalVocabCount: Int,
    totalNvvCount: Int,
    onNavigate: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("🎓 SuperGerman Suite", fontWeight = FontWeight.Bold, color = TextWhite, fontSize = 16.sp)
                    }
                },
                actions = {
                    Surface(
                        color = Color(0xFF1E293B),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text("⚡", fontSize = 12.sp)
                            Text("${userStats.xp} XP", fontWeight = FontWeight.Bold, color = GermanGold, fontSize = 12.sp)
                            Spacer(Modifier.width(4.dp))
                            Text("🔥", fontSize = 12.sp)
                            Text("${userStats.streakCount}d", fontWeight = FontWeight.Bold, color = Color(0xFFF97316), fontSize = 12.sp)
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Gamified Learning Tree Banner Launcher
            Surface(
                modifier = Modifier.fillMaxWidth().clickable { onNavigate("learning_path") },
                color = Color(0xFF1E293B),
                shape = RoundedCornerShape(18.dp),
                border = androidx.compose.foundation.BorderStroke(2.dp, Color(0xFF58CC02))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("🗺️ Duolingo-Style Lesson Tree", fontWeight = FontWeight.ExtraBold, color = Color(0xFF58CC02), fontSize = 15.sp)
                        Text("Step-by-step 3-in-1 lessons (Vocab + Collocations + Grammar)", fontSize = 11.sp, color = TextMuted)
                    }
                    Icon(Icons.Default.Map, contentDescription = "Path", tint = Color(0xFF58CC02), modifier = Modifier.size(32.dp))
                }
            }

            // Grammar Compendium Banner
            Surface(
                modifier = Modifier.fillMaxWidth().clickable { onNavigate("grammar") },
                color = Color(0xFF1E293B),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFFEAB308))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("📘 A1–C1 Grammar Compendium", fontWeight = FontWeight.Bold, color = Color(0xFFEAB308), fontSize = 14.sp)
                        Text("Rules, formulas, declensions, Passiv, & Konjunktiv I/II", fontSize = 11.sp, color = TextMuted)
                    }
                    Icon(Icons.Default.MenuBook, contentDescription = "Grammar", tint = Color(0xFFEAB308), modifier = Modifier.size(26.dp))
                }
            }

            Text("Interactive Practice Modes", fontWeight = FontWeight.Bold, color = TextWhite, fontSize = 15.sp)

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ModeButton(
                    modifier = Modifier.weight(1f),
                    title = "SM-2 Flashcards",
                    subtitle = "$dueSrsCount cards due",
                    icon = Icons.Default.Psychology,
                    onClick = { onNavigate("srs_review") }
                )
                ModeButton(
                    modifier = Modifier.weight(1f),
                    title = "NVV Collocations",
                    subtitle = "7,500 Pairs",
                    icon = Icons.Default.Extension,
                    onClick = { onNavigate("nvv_cloze") }
                )
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ModeButton(
                    modifier = Modifier.weight(1f),
                    title = "Verben + Preps",
                    subtitle = "2,000 Verbs",
                    icon = Icons.Default.PushPin,
                    onClick = { onNavigate("verb_prep") }
                )
                ModeButton(
                    modifier = Modifier.weight(1f),
                    title = "Spoken German",
                    subtitle = "Modalpartikeln",
                    icon = Icons.Default.Chat,
                    onClick = { onNavigate("conversational") }
                )
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ModeButton(
                    modifier = Modifier.weight(1f),
                    title = "TeKaMoLo Syntax",
                    subtitle = "Word Order Matrix",
                    icon = Icons.Default.Build,
                    onClick = { onNavigate("syntax_builder") }
                )
                ModeButton(
                    modifier = Modifier.weight(1f),
                    title = "Corpus Explorer",
                    subtitle = "Unified Search",
                    icon = Icons.Default.Search,
                    onClick = { onNavigate("corpus_search") }
                )
            }
        }
    }
}

@Composable
fun ModeButton(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier.clickable { onClick() },
        color = CardBackground,
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF334155))
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Icon(icon, contentDescription = title, tint = LevelC1LightPurple, modifier = Modifier.size(24.dp))
            Text(title, fontWeight = FontWeight.Bold, color = TextWhite, fontSize = 12.sp)
            Text(subtitle, fontSize = 10.sp, color = TextMuted)
        }
    }
}
