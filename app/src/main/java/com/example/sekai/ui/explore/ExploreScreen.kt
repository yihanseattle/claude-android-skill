package com.example.sekai.ui.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sekai.ui.theme.SekaiTheme

private data class GameCard(val title: String, val author: String, val likes: String, val color: Color)

private val featuredCards = listOf(
    GameCard("Mario 2", "@Slavik", "5.1k", Color(0xFF5C94FC)),
    GameCard("Try Not To Laugh", "@LEO Skibidi", "4.5k", Color(0xFF3A1F1F)),
    GameCard("Brutal Boss Si…", "@Amila Delic", "3.2k", Color(0xFF101010)),
)

private val categories = listOf("Explore", "Game", "Horror", "Quiz", "Roleplay")

/** Explore tab: category tab row, a featured banner, and an "Everyone's Playing" card rail. */
@Composable
fun ExploreScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp),
    ) {
        Spacer(Modifier.height(12.dp))
        CategoryRow()
        Spacer(Modifier.height(16.dp))
        FeaturedBanner()
        Spacer(Modifier.height(24.dp))
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Text("Everyone's Playing", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Spacer(Modifier.weight(1f))
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color.White)
        }
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            featuredCards.forEach { GamePoster(it) }
        }
    }
}

@Composable
private fun CategoryRow() {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        categories.forEachIndexed { index, name ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = name,
                    color = if (index == 0) Color.White else Color(0xFF7A7A7A),
                    fontWeight = if (index == 0) FontWeight.Bold else FontWeight.Normal,
                    fontSize = 20.sp,
                )
                if (index == 0) {
                    Spacer(Modifier.height(4.dp))
                    Box(Modifier.width(28.dp).height(3.dp).background(Color.White))
                }
            }
            Spacer(Modifier.size(16.dp))
        }
        Spacer(Modifier.weight(1f))
        Icon(Icons.Filled.Search, contentDescription = "Search", tint = Color.White)
    }
}

@Composable
private fun FeaturedBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .background(
                Brush.horizontalGradient(listOf(Color(0xFF5C94FC), Color(0xFF1A1A1A))),
                RoundedCornerShape(12.dp),
            ),
    ) {
        Column(modifier = Modifier.align(Alignment.CenterEnd).padding(end = 24.dp), horizontalAlignment = Alignment.End) {
            DifficultyPill("NOOB", Color(0xFF2F6BFF))
            Spacer(Modifier.height(8.dp))
            DifficultyPill("EASY", Color(0xFF2E7D32))
            Spacer(Modifier.height(8.dp))
            DifficultyPill("MEDIUM", Color(0xFFC75B12))
            Spacer(Modifier.height(8.dp))
            DifficultyPill("HARD", Color(0xFF7A1414))
        }
        Column(modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Try Not To Laugh", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("@Best999gamer", color = Color(0xFFCCCCCC), fontSize = 13.sp)
                Spacer(Modifier.size(8.dp))
                Icon(Icons.Filled.Favorite, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                Spacer(Modifier.size(4.dp))
                Text("5.0k", color = Color.White, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun DifficultyPill(label: String, color: Color) {
    Box(
        modifier = Modifier
            .width(180.dp)
            .height(40.dp)
            .background(color, RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Text(label, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
    }
}

@Composable
private fun GamePoster(card: GameCard) {
    Column(modifier = Modifier.width(150.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
                .background(card.color, RoundedCornerShape(10.dp)),
        )
        Spacer(Modifier.height(8.dp))
        Text(card.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp, maxLines = 1)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(card.author, color = Color(0xFF9E9E9E), fontSize = 12.sp)
            Spacer(Modifier.weight(1f))
            Icon(Icons.Filled.Favorite, contentDescription = null, tint = Color(0xFF9E9E9E), modifier = Modifier.size(12.dp))
            Spacer(Modifier.size(4.dp))
            Text(card.likes, color = Color(0xFF9E9E9E), fontSize = 12.sp)
        }
    }
}

@Preview(name = "Explore", device = "spec:width=411dp,height=891dp", showBackground = true)
@Composable
private fun ExploreScreenPreview() {
    SekaiTheme { ExploreScreen() }
}
