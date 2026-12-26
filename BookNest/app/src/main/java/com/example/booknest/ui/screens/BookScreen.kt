package com.example.booknest.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.booknest.R
import com.example.booknest.data.*
import com.example.booknest.ui.components.*
import com.example.booknest.ui.navigation.Routes
import com.example.booknest.ui.theme.*
import com.example.booknest.viewmodel.*


@Composable
fun BooksScreen(
    vm: LibraryViewModel,
    onTab: (String) -> Unit,
    onBook: (Long) -> Unit,
    onAdd: () -> Unit
) {
    val items by vm.filteredBooks.collectAsState()
    val total by vm.totalBooks.collectAsState()
    val f by vm.filters.collectAsState()
    val genres by vm.genres.collectAsState()
    val owners by vm.family.collectAsState()
    var showFilters by remember { mutableStateOf(false) }

    TabScaffold(Routes.BOOKS, onTab) { pad ->
        Column(
            Modifier.padding(pad)
        ) {
            ScreenHeader(stringResource(R.string.books_title), onAdd)
            Row(
                Modifier.padding(horizontal = Dimens.ScreenPadding, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SearchPill(
                    f.query,
                    stringResource(R.string.books_search_hint),
                    { vm.filters.value = f.copy(query = it) },
                    Modifier.weight(1f)
                )
                Spacer(Modifier.width(8.dp))
                FilledTonalIconButton(
                    { showFilters = !showFilters },
                    colors = IconButtonDefaults.filledTonalIconButtonColors(containerColor = CardGray)
                ) {
                    Icon(AppIcons.Filter,
                        stringResource(R.string.cd_filters)
                    )
                }
            }

            if (showFilters) {
                Row(
                    modifier = Modifier
                        .padding(horizontal = Dimens.ScreenPadding)
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterDropdown(
                        stringResource(R.string.filter_status),
                        ReadingStatus.entries,
                        f.status,
                        { stringResource(it.labelRes()) }
                    ) {
                        vm.filters.value = f.copy(status = it)
                    }
                    FilterDropdown(
                        stringResource(R.string.book_genre),
                        genres,
                        f.genre,
                        { it }
                    ) {
                        vm.filters.value = f.copy(genre = it)
                    }
                    FilterDropdown(
                        stringResource(R.string.filter_owner),
                        owners,
                        f.owner,
                        { it }
                    ) {
                        vm.filters.value = f.copy(owner = it)
                    }
                    if (f.isActive) AssistChip(
                        onClick = vm::resetFilters,
                        label = { Text(stringResource(R.string.filter_reset)) },
                        shape = CircleShape
                    )
                }
                Spacer(Modifier.height(8.dp))
            }

            if (total == 0) {
                EmptyState(
                    AppIcons.Book,
                    stringResource(R.string.books_empty_title),
                    stringResource(R.string.books_empty_text),
                    stringResource(R.string.books_empty_button),
                    onAdd, Modifier.weight(1f).fillMaxWidth(),
                    footer = stringResource(R.string.books_empty_footer)
                )
            } else {
                val home = items.count { it.book.hasPhysicalCopy }
                Row(
                    Modifier.padding(start = Dimens.ScreenPadding, end = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        stringResource(R.string.books_summary,
                            booksText(items.size), home, items.size - home),
                        Modifier.weight(1f),
                        style = MaterialTheme.typography.bodySmall,
                        color = Muted
                    )
                    IconButton(
                        { vm.filters.value = f.copy(sortDesc = !f.sortDesc) }
                    ) {
                        Icon(
                            AppIcons.Sort,
                            stringResource(R.string.cd_sort),
                            tint = Muted
                        )
                    }
                }
                if (items.isEmpty()) {
                    Column(
                        Modifier.padding(Dimens.ScreenPadding)
                    ) {
                        Text(
                            stringResource(R.string.not_found),
                            color = Muted
                        )
                        TextButton(vm::resetFilters) {
                            Text(
                                stringResource(R.string.filters_reset_all)
                            )
                        }
                    }
                } else LazyColumn {
                    items(items, key = { it.book.id }) { BookRow(it) { onBook(it.book.id) } }
                }
            }
        }
    }
}