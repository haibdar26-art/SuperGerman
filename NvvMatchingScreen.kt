package com.supergerman.fluency.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Extension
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

data class MatchTile(
    val id: String,
    val text: String,
    val pairKey: String,
    val type: String, // "NOUN" or "VERB"
    var isMatched: Boolean = false,
    var isSelected: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NvvMatchingScreen(
    nvvList: List<NvvEntity>,
    onRewardXp: (Int) -> Unit,
    onBack: () -> Unit
) {
    var tiles by remember { mutableStateOf<List<MatchTile>>(emptyList()) }
    var selectedTile by remember { mutableStateOf<MatchTile?>(null) }
    var feedbackMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(nvvList) {
        if (nvvList.isNotEmpty()) {
            val sampleNvv = nvvList.take(6)
            val generatedTiles = mutableListOf<MatchTile>()
            sampleNvv.forEachIndexed { idx, item ->
                generatedTiles.add(MatchTile("n_$idx", item.noun, item.id, "NOUN"))
                generatedTiles.add(MatchTile("v_$idx", item.verb, item.id, "VERB"))
            }
            tiles = generatedTiles.shuffled()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Collocation Pair Matcher Matrix", color = TextWhite) },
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
            Text("Match Noun with its canonical Verb Collocation:", color = GermanGold, fontSize = 13.sp, fontWeight = FontWeight.Bold)

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(tiles, key = { it.id }) { tile ->
                    val animatedBg by animateColorAsState(
                        targetValue = when {
                            tile.isMatched -> Color(0xFF10B981)
                            tile.isSelected -> GermanGold
                            else -> CardBackground
                        },
                        label = "TileBg"
                    )

                    Surface(
                        modifier = Modifier
                            .height(80.dp)
                            .clickable(enabled = !tile.isMatched) {
                                if (selectedTile == null) {
                                    tiles = tiles.map { if (it.id == tile.id) it.copy(isSelected = true) else it }
                                    selectedTile = tile
                                } else if (selectedTile?.id != tile.id) {
                                    val prev = selectedTile!!
                                    if (prev.pairKey == tile.pairKey && prev.type != tile.type) {
                                        // Match success!
                                        tiles = tiles.map {
                                            if (it.id == tile.id || it.id == prev.id) it.copy(isMatched = true, isSelected = false) else it
                                        }
                                        feedbackMessage = "✅ Perfect Collocation Matched! (+15 XP)"
                                        onRewardXp(15)
                                    } else {
                                        // Match failed
                                        feedbackMessage = "❌ Incorrect pair combination."
                                        tiles = tiles.map { it.copy(isSelected = false) }
                                    }
                                    selectedTile = null
                                }
                            },
                        color = animatedBg,
                        shape = RoundedCornerShape(14.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF334155))
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(8.dp)) {
                            Text(
                                text = tile.text,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = if (tile.isMatched) Color.White else TextWhite
                            )
                        }
                    }
                }
            }

            feedbackMessage?.let { msg ->
                Text(msg, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = AccentGreen)
            }
        }
    }
}
