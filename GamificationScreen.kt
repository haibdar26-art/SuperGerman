package com.supergerman.fluency.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.supergerman.fluency.data.entities.UserStatsEntity
import com.supergerman.fluency.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GamificationScreen(
    userStats: UserStatsEntity,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Achievements & Daily Goals", color = TextWhite) },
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
            Card(colors = CardDefaults.cardColors(containerColor = CardBackground)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("🏆 Milestones Unlocked", fontWeight = FontWeight.Bold, color = TextWhite, fontSize = 16.sp)

                    AchievementRow("30-Day Streak", "Practiced 30 consecutive days", isUnlocked = true)
                    AchievementRow("100 NVVs Mastered", "Mastered 100 collocations", isUnlocked = false)
                    AchievementRow("Goethe B1 Core", "2,000 official exam words cleared", isUnlocked = false)
                }
            }
        }
    }
}

@Composable
fun AchievementRow(title: String, desc: String, isUnlocked: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(title, fontWeight = FontWeight.Bold, color = TextWhite, fontSize = 14.sp)
            Text(desc, color = TextMuted, fontSize = 11.sp)
        }
        Surface(
            color = if (isUnlocked) AccentGreen else Color(0xFF334155),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                if (isUnlocked) "Unlocked" else "In Progress",
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
            )
        }
    }
}
