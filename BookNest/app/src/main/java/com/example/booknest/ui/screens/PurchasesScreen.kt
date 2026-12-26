package com.example.booknest.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.booknest.R
import com.example.booknest.ui.components.*
import com.example.booknest.ui.navigation.Routes
import com.example.booknest.ui.theme.*
import com.example.booknest.viewmodel.*


@Composable
fun PurchasesScreen(
    vm: LibraryViewModel,
    onTab: (String) -> Unit,
    onBook: (Long) -> Unit,
    onAdd: () -> Unit
) {
    val list by vm.purchases.collectAsState()

    TabScaffold(Routes.PURCHASES, onTab) { pad ->
        LazyColumn(
            Modifier.padding(pad)
        ) {
            item { ScreenHeader(stringResource(R.string.purchases_title), onAdd) }
            if (list.isNotEmpty()) item {
                Surface(
                    color = Blush, shape = Dimens.CardShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = Dimens.ScreenPadding, vertical = 16.dp)
                ) {
                    Row(
                        Modifier.padding(16.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            AppIcons.Bookmark,
                            null,
                            tint = Terracotta
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                stringResource(R.string.purchases_banner_title),
                                color = Terracotta,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                stringResource(R.string.purchases_banner_text, booksText(list.size)),
                                color = Terracotta,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
            items(list, key = { it.book.id }) { BookRow(it) { onBook(it.book.id) } }
            item {
                PrimaryButton(
                    stringResource(R.string.purchases_add),
                    onAdd,
                    Modifier.padding(horizontal = Dimens.ScreenPadding, vertical = 24.dp),
                    icon = AppIcons.Add
                )
            }
            item {
                Column(
                    Modifier.padding(horizontal = Dimens.ScreenPadding, vertical = 8.dp)
                ) {
                    Text(
                        stringResource(R.string.purchases_hint_title),
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        stringResource(R.string.purchases_hint_text),
                        color = Muted
                    )
                }
            }
        }
    }
}