package com.sportlivepro

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Capa gráfica de partido para la vista previa.
 * En esta versión todavía no se mezcla con los frames del encoder.
 */
@Composable
fun MatchGraphics(
    local: String,
    away: String,
    homeScore: Int,
    awayScore: Int,
    period: String,
    time: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .background(Color(0xE6000000), RoundedCornerShape(10.dp))
            .padding(horizontal = 14.dp, vertical = 9.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(local.ifBlank { "LOCAL" }.take(12), color = Color.White, fontSize = 14.sp)
        Text("$homeScore - $awayScore", color = Color(0xFF39D98A), fontSize = 22.sp)
        Text(away.ifBlank { "VISITANTE" }.take(12), color = Color.White, fontSize = 14.sp)
        Text("$period  $time", color = Color.White, fontSize = 12.sp)
    }
}
