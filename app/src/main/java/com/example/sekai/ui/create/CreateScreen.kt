package com.example.sekai.ui.create

import androidx.compose.foundation.background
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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sekai.ui.theme.SekaiTheme

/**
 * Center "+" tab. Recreates the "Create Sekai" screen, but its text field is a URL input: submitting
 * stores the URL as the Home pager's default page (page 0) and switches back to Home.
 */
@Composable
fun CreateScreen(
    uiState: CreateUiState,
    onInputChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp),
    ) {
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color.White,
                modifier = Modifier.size(24.dp),
            )
            Spacer(Modifier.weight(1f))
            Text("Create Sekai", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(Modifier.weight(1f))
            Spacer(Modifier.size(24.dp))
        }

        Spacer(Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(Color(0xFF161618), RoundedCornerShape(16.dp))
                .padding(8.dp),
        ) {
            TextField(
                value = uiState.input,
                onValueChange = onInputChange,
                placeholder = {
                    Text(
                        "Enter a URL to load as your home page…",
                        color = Color(0xFF6E6E6E),
                        fontSize = 22.sp,
                    )
                },
                textStyle = LocalTextStyle.current.copy(fontSize = 22.sp),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Uri,
                    imeAction = ImeAction.Go,
                ),
                keyboardActions = KeyboardActions(onGo = { onSubmit() }),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = Color.White,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                ),
                modifier = Modifier.fillMaxSize(),
            )
            Icon(
                Icons.Filled.Mic,
                contentDescription = "Voice input",
                tint = Color(0xFFB0B0B0),
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(12.dp)
                    .size(28.dp),
            )
        }

        if (uiState.error != null) {
            Spacer(Modifier.height(8.dp))
            Text(uiState.error, color = Color(0xFFFF5252), fontSize = 14.sp)
        }

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            ActionChip(Icons.Filled.Lightbulb, "Ideas")
            ActionChip(Icons.Filled.Image, "Image")
            ActionChip(Icons.Filled.MusicNote, "Music")
            ActionChip(Icons.Filled.Build, "Toolbox")
        }

        Spacer(Modifier.height(24.dp))

        Row(verticalAlignment = Alignment.Bottom) {
            Text("Need inspiration?", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(Modifier.size(8.dp))
            Text("Tap to remix", color = Color(0xFF9E9E9E), fontSize = 14.sp)
        }

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            InspirationCard("Neon Rhythm", Color(0xFF0E0E10), Modifier.weight(1f))
            InspirationCard("pixal sandbox", Color(0xFF120A1E), Modifier.weight(1f))
        }
    }
}

@Composable
private fun ActionChip(icon: ImageVector, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
        Spacer(Modifier.size(6.dp))
        Text(label, color = Color.White, fontSize = 15.sp)
    }
}

@Composable
private fun InspirationCard(title: String, bg: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .aspectRatio(0.95f)
            .background(bg, RoundedCornerShape(12.dp))
            .padding(12.dp),
        contentAlignment = Alignment.BottomStart,
    ) {
        Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
    }
}

@Preview(name = "Create", device = "spec:width=411dp,height=891dp", showBackground = true)
@Composable
private fun CreateScreenPreview() {
    SekaiTheme {
        CreateScreen(
            uiState = CreateUiState(),
            onInputChange = {},
            onSubmit = {},
            onBack = {},
        )
    }
}
