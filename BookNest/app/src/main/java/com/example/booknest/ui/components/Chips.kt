package com.example.booknest.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.booknest.R
import com.example.booknest.data.*
import com.example.booknest.ui.theme.*

@Composable
fun StatusChip(status: ReadingStatus) {
    val (bg, fg) = when (status) {
        ReadingStatus.ABANDONED -> Blush to Terracotta
        ReadingStatus.PLANNED -> CardGray to Graphite
        else -> OliveLight to Olive
    }
    Surface(color = bg, shape = CircleShape) {
        Text(
            stringResource(status.labelRes()), Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            color = fg,
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Composable
fun <T> FilterDropdown(label: String, options: List<T>, selected: T?, text: @Composable (T) -> String, onSelect: (T?) -> Unit) {
    var open by remember { mutableStateOf(false) }
    Box {
        FilterChip(
            selected = selected != null,
            onClick = { open = true },
            label = { Text(selected?.let { text(it) } ?: label) },
            shape = CircleShape,
            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = OliveLight)
        )
        DropdownMenu(open, { open = false }) {
            DropdownMenuItem({ Text(stringResource(R.string.filter_all)) }, { onSelect(null); open = false })
            options.forEach { DropdownMenuItem({ Text(text(it)) }, { onSelect(it); open = false }) }
        }
    }
}