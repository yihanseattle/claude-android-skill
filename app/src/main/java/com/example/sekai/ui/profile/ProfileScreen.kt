package com.example.sekai.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sekai.ui.theme.SekaiTheme

/** Profile tab: top bar, avatar/name/bio, stat row, content tab row, and an empty state. */
@Composable
fun ProfileScreen(
    displayName: String = "Yi Han",
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp),
    ) {
        Spacer(Modifier.height(8.dp))
        TopBar()
        Spacer(Modifier.height(16.dp))
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Box(Modifier.size(96.dp).background(Color(0xFF2A2A2E), CircleShape), contentAlignment = Alignment.Center) {
                Icon(Icons.Filled.Person, contentDescription = null, tint = Color(0xFF6E6E6E), modifier = Modifier.size(56.dp))
            }
        }
        Spacer(Modifier.height(12.dp))
        Text(displayName, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Box(
                modifier = Modifier.background(Color.White, RoundedCornerShape(20.dp)).padding(horizontal = 20.dp, vertical = 8.dp),
            ) {
                Text("+ Add Bio", color = Color.Black, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            }
        }
        Spacer(Modifier.height(20.dp))
        StatRow()
        Spacer(Modifier.height(16.dp))
        ContentTabRow()
        EmptyState()
    }
}

@Composable
private fun TopBar() {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.border(1.dp, Color(0xFF3A3A3E), RoundedCornerShape(20.dp)).padding(horizontal = 14.dp, vertical = 8.dp),
        ) {
            Icon(Icons.Filled.Public, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
            Spacer(Modifier.size(6.dp))
            Text("Community", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        }
        Spacer(Modifier.weight(1f))
        Icon(Icons.Filled.Notifications, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp))
        Spacer(Modifier.size(16.dp))
        Icon(Icons.Filled.Settings, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp))
    }
}

@Composable
private fun StatRow() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
        Stat("0", "Following")
        Stat("0", "Followers")
        Stat("0", "Likes & Saves")
    }
}

@Composable
private fun Stat(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text(label, color = Color(0xFF9E9E9E), fontSize = 13.sp)
    }
}

@Composable
private fun ContentTabRow() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Filled.GridView, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp))
        Icon(Icons.Filled.Bookmark, contentDescription = null, tint = Color(0xFF6E6E6E), modifier = Modifier.size(24.dp))
        Icon(Icons.Filled.Favorite, contentDescription = null, tint = Color(0xFF6E6E6E), modifier = Modifier.size(24.dp))
        Text("RP & Stories", color = Color(0xFF6E6E6E), fontSize = 15.sp)
    }
}

@Composable
private fun EmptyState() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 80.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("No Sekais Yet?", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(Modifier.height(8.dp))
        Text("Don't be shy, create something now!", color = Color(0xFF9E9E9E), fontSize = 15.sp)
        Spacer(Modifier.height(16.dp))
        Box(
            modifier = Modifier.background(Color(0xFF6E6E6E), RoundedCornerShape(24.dp)).padding(horizontal = 28.dp, vertical = 12.dp),
        ) {
            Text("Create New Sekai", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
        }
    }
}

@Preview(name = "Profile", device = "spec:width=411dp,height=891dp", showBackground = true)
@Composable
private fun ProfileScreenPreview() {
    SekaiTheme { ProfileScreen() }
}
