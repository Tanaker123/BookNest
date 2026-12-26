package com.example.booknest.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.booknest.ui.theme.*

@Composable
fun EmptyState(
    icon: ImageVector,
    title: String,
    text: String,
    button: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    footer: String? = null
) {
    Column(
        modifier.padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(Modifier.size(156.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(OliveLight),
                Alignment.Center
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Spine(Olive, 70);
                    Spine(Terracotta, 90);
                    Spine(Ochre, 62)
                }
            }
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Surface0),
                Alignment.Center
            ) {
                Icon(
                    icon,
                    null,
                    tint = Olive
                )
            }
        }
        Spacer(Modifier.height(24.dp))
        Text(
            title,
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text,
            color = Muted,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(Modifier.height(24.dp))
        PrimaryButton(
            button,
            onClick,
            icon = AppIcons.Add
        )
        if (footer != null) {
            Spacer(Modifier.height(24.dp))
            Text(
                footer,
                color = Muted,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun Spine(color: Color, height: Int) {
    Box(
        modifier = Modifier
            .width(22.dp)
            .height(height.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(color)
    )
}