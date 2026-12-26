package com.example.booknest.ui.components

import androidx.annotation.StringRes
import androidx.compose.runtime.*
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.res.pluralStringResource
import com.example.booknest.R
import com.example.booknest.data.*

fun initials(name: String): String =
    name.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }.take(2)
        .joinToString("") { it.first().uppercase() }

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun booksText(n: Int): String = pluralStringResource(R.plurals.books_count, n, n)

@StringRes
fun ReadingStatus.labelRes(): Int = when (this) {
    ReadingStatus.PLANNED -> R.string.status_planned
    ReadingStatus.READING -> R.string.status_reading
    ReadingStatus.READ -> R.string.status_read
    ReadingStatus.ABANDONED -> R.string.status_abandoned
}