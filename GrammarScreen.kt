package com.supergerman.fluency.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.supergerman.fluency.data.entities.GrammarEntity
import com.supergerman.fluency.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GrammarScreen(
    grammarList: List<GrammarEntity>,
    onBack: () -> Unit
) {
    var selectedLevel by remember { mutableStateOf("ALL") }

    val filteredList = remember(selectedLevel, grammarList) {
        if (selectedLevel == "ALL") grammarList else grammarList.filter { it.cefrLevel.contains(selectedLevel, ignoreCase = true) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("A1–C1 Grammar Compendium", color = TextWhite) },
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedLevel == "ALL",
                    onClick = { selectedLevel = "ALL" },
                    label = { Text("All Levels") }
                )
                FilterChip(
                    selected = selectedLevel == "A1",
                    onClick = { selectedLevel = "A1" },
                    label = { Text("A1-A2") }
                )
                FilterChip(
                    selected = selectedLevel == "B1",
                    onClick = { selectedLevel = "B1" },
                    label = { Text("B1") }
                )
                FilterChip(
                    selected = selectedLevel == "B2",
                    onClick = { selectedLevel = "B2" },
                    label = { Text("B2") }
                )
                FilterChip(
                    selected = selectedLevel == "C1",
                    onClick = { selectedLevel = "C1" },
                    label = { Text("C1") }
                )
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredList, key = { it.id }) { item ->
                    GrammarCard(item)
                }
            }
        }
    }
}

@Composable
fun GrammarCard(item: GrammarEntity) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(color = GermanGold, shape = RoundedCornerShape(6.dp)) {
                    Text(item.cefrLevel, color = Color.Black, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp))
                }
                Text(item.category, fontSize = 11.sp, color = TextMuted)
            }

            Text(item.title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextWhite)

            Surface(color = Color(0x22EAB308), border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEAB308)), shape = RoundedCornerShape(8.dp)) {
                Text(item.formula, color = GermanGold, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(8.dp))
            }

            Text("🇬🇧 ${item.explanationEn}", fontSize = 12.sp, color = TextWhite)
            Text("🇫🇷 ${item.explanationFr}", fontSize = 11.sp, color = TextMuted)

            Surface(color = Color(0xFF0F172A), shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                Text(item.declensionTable, fontSize = 11.sp, color = Color(0xFF38BDF8), modifier = Modifier.padding(10.dp))
            }

            Text("\"${item.exampleDe}\"", fontSize = 12.sp, color = GermanGold, fontWeight = FontWeight.SemiBold)
        }
    }
}
