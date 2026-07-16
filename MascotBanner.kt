package com.supergerman.fluency.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.supergerman.fluency.ui.theme.GermanGold
import com.supergerman.fluency.ui.theme.TextMuted
import com.supergerman.fluency.ui.theme.TextWhite

data class MascotInfo(
    val icon: String, // "🐧", "🐨", "🦘", "🐒", "🐬"
    val name: String, // "Fritz the Penguin"
    val role: String  // "App Emblem & German Coach"
)

@Composable
fun MascotBanner(
    mascot: MascotInfo = MascotInfo("🐧", "Fritz the Penguin", "App Emblem & Fluency Guide"),
    speechText: String = "Hallo! Let's master 'die Entscheidung' and test your German speaking today!"
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
        shape = RoundedCornerShape(20.dp),
        border = androidx.compose.foundation.BorderStroke(2.dp, GermanGold),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(mascot.icon, fontSize = 38.sp)

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${mascot.name.uppercase()}:",
                    fontWeight = FontWeight.Black,
                    fontSize = 10.sp,
                    color = GermanGold
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "\"$speechText\"",
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = TextWhite,
                    lineHeight = 16.sp
                )
            }
        }
    }
}
