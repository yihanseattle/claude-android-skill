package com.example.sekai.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Reply
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sekai.ui.theme.InstrumentBlue
import com.example.sekai.ui.theme.InstrumentCyan
import com.example.sekai.ui.theme.InstrumentGreen
import com.example.sekai.ui.theme.InstrumentOrange
import com.example.sekai.ui.theme.InstrumentRed
import com.example.sekai.ui.theme.InstrumentYellow
import com.example.sekai.ui.theme.SekaiAccentBlue
import com.example.sekai.ui.theme.SekaiPrimary

/**
 * Compose-only stand-in for a live WebView, used in previews and screenshot tests. It reproduces the
 * "Symphony Sketchpad" page chrome from the Home reference screenshot so the Home preview can be
 * visually compared against it without a real WebView (which cannot render in `@Preview`).
 */
@Composable
fun WebPagePlaceholder(
    url: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF050505))
            .padding(horizontal = 16.dp),
    ) {
        Spacer(Modifier.height(12.dp))
        SymphonyTopBar()
        Spacer(Modifier.height(16.dp))
        ComposeCanvas()
        Spacer(Modifier.height(16.dp))
        PaletteHeader()
        Spacer(Modifier.height(12.dp))
        InstrumentGrid()
        Spacer(Modifier.weight(1f))
        SocialBar()
        Spacer(Modifier.height(12.dp))
        AuthorRow()
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun SymphonyTopBar() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(SekaiPrimary, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(Icons.Filled.MusicNote, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
        }
        Spacer(Modifier.size(12.dp))
        Text("SYMPHONY", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(Modifier.weight(1f))
        CircleIconButton(Icons.Filled.Replay, Color(0xFF2A2A2E))
        Spacer(Modifier.size(8.dp))
        CircleIconButton(Icons.Filled.Delete, Color(0xFF2A2A2E))
        Spacer(Modifier.size(8.dp))
        CircleIconButton(Icons.AutoMirrored.Filled.Reply, SekaiAccentBlue)
    }
}

@Composable
private fun CircleIconButton(icon: androidx.compose.ui.graphics.vector.ImageVector, bg: Color) {
    Box(
        modifier = Modifier.size(40.dp).background(bg, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
    }
}

@Composable
private fun ComposeCanvas() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
            .background(Color(0xFF111114), RoundedCornerShape(4.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Filled.TouchApp, contentDescription = null, tint = Color.White, modifier = Modifier.size(48.dp))
            Spacer(Modifier.height(12.dp))
            Text("Tap & Drag to Compose", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .size(56.dp)
                .background(Color(0xFF0B3B1E), CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = InstrumentGreen, modifier = Modifier.size(28.dp))
        }
    }
}

@Composable
private fun PaletteHeader() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("MUSIC PALETTE", color = Color(0xFF9E9E9E), fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
        Spacer(Modifier.weight(1f))
        Text("TRUMPET", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
    }
}

@Composable
private fun InstrumentGrid() {
    val instruments = listOf(
        "TRUMPET" to InstrumentRed,
        "PIANO" to InstrumentOrange,
        "CYMBALS" to InstrumentYellow,
        "XYLOPHONE" to InstrumentGreen,
        "BASS" to InstrumentCyan,
        "DRUM" to InstrumentBlue,
    )
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        instruments.chunked(3).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEachIndexed { index, (name, color) ->
                    InstrumentTile(name, color, selected = name == "TRUMPET", modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun InstrumentTile(name: String, color: Color, selected: Boolean, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .aspectRatio(1.1f)
            .background(Color(0xFF1A1A1C), RoundedCornerShape(12.dp))
            .then(
                if (selected) Modifier.border(2.dp, InstrumentRed, RoundedCornerShape(12.dp)) else Modifier,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(28.dp).background(color, CircleShape))
            Spacer(Modifier.height(10.dp))
            Text(name, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
private fun SocialBar() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        SocialStat(Icons.Filled.Favorite, "2.4k")
        Spacer(Modifier.size(20.dp))
        SocialStat(Icons.Filled.ChatBubbleOutline, "111")
        Spacer(Modifier.size(20.dp))
        SocialStat(Icons.Filled.Bookmark, "767")
        Spacer(Modifier.weight(1f))
        Icon(Icons.AutoMirrored.Filled.Reply, contentDescription = null, tint = Color(0xFF9E9E9E), modifier = Modifier.size(22.dp))
    }
}

@Composable
private fun SocialStat(icon: androidx.compose.ui.graphics.vector.ImageVector, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = Color(0xFF9E9E9E), modifier = Modifier.size(22.dp))
        Spacer(Modifier.size(6.dp))
        Text(value, color = Color(0xFF9E9E9E), fontSize = 14.sp)
    }
}

@Composable
private fun AuthorRow() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(40.dp).background(SekaiPrimary, CircleShape))
        Spacer(Modifier.size(12.dp))
        Column {
            Text("Sekai's friend", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text("[Symph…] Symphony Sketchpad", color = Color(0xFF9E9E9E), fontSize = 13.sp)
        }
        Spacer(Modifier.weight(1f))
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Filled.Replay, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
            Text("14", color = Color.White, fontSize = 12.sp)
        }
    }
}
