package com.example.booknest.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.booknest.R
import com.example.booknest.data.*
import com.example.booknest.ui.theme.*

@Composable
fun BookRow(item: BookItem, onClick: () -> Unit) {
    val b = item.book
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = Dimens.ScreenPadding, vertical = 12.dp
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Cover(b.coverPath, 56.dp, 80.dp)
        Spacer(Modifier.width(16.dp))
        Column(
            Modifier.weight(1f)
        ) {
            Text(
                b.title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
            Text(
                item.authorName,
                style = MaterialTheme.typography.bodySmall,
                color = Muted
            )
            Spacer(Modifier.height(6.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusChip(b.status)
                if (!b.hasPhysicalCopy) {
                    Spacer(Modifier.width(8.dp))
                    Text(
                        stringResource(R.string.book_buy),
                        color = Terracotta,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
        }
        Icon(
            AppIcons.ChevronRight,
            null,
            tint = Muted
        )
    }
    HorizontalDivider(Modifier.padding(horizontal = Dimens.ScreenPadding), color = Line)
}