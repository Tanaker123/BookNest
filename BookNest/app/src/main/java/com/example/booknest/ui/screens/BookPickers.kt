package com.example.booknest.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import com.example.booknest.data.*
import com.example.booknest.ui.components.*
import com.example.booknest.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthorPicker(
    authors: List<AuthorWithCount>,
    bookTitle: String,
    selected: Long,
    onSelect: (Long) -> Unit,
    onCreate: (String) -> Unit,
    onCancel: () -> Unit
) {
    var sel by remember { mutableStateOf(selected) }
    var query by remember { mutableStateOf("") }
    var showAdd by remember { mutableStateOf(false) }
    val shown = authors.filter { it.author.fullName.contains(query.trim(), ignoreCase = true) }

    Scaffold(containerColor = Cream, topBar = { DetailTopBar(stringResource(R.string.author_pick), onCancel) }) { pad ->
        Column(
            Modifier.padding(pad)
        ) {
            SearchPill(
                query,
                stringResource(R.string.search_author_hint),
                { query = it },
                Modifier.padding(horizontal = Dimens.ScreenPadding)
            )
            Text(
                if (bookTitle.isBlank()) stringResource(R.string.picker_author_subtitle)
                else stringResource(R.string.picker_author_subtitle_book, bookTitle),
                Modifier.padding(horizontal = Dimens.ScreenPadding, vertical = 12.dp),
                style = MaterialTheme.typography.bodySmall,
                color = Muted
            )
            LazyColumn(Modifier.weight(1f)) {
                items(shown, key = { it.author.id }) { (a, count) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { sel = a.id }
                            .padding(horizontal = Dimens.ScreenPadding, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Avatar(a.photoPath, a.fullName, 52.dp)
                        Spacer(Modifier.width(16.dp))
                        Column(
                            Modifier.weight(1f)
                        ) {
                            Text(
                                a.fullName,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                booksText(count),
                                style = MaterialTheme.typography.bodySmall,
                                color = Muted
                            )
                        }
                        RadioButton(
                            sel == a.id,
                            null,
                            colors = RadioButtonDefaults.colors(selectedColor = Olive)
                        )
                    }
                    HorizontalDivider(Modifier.padding(horizontal = Dimens.ScreenPadding), color = Line)
                }
            }
            Column(
                Modifier.padding(Dimens.ScreenPadding),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TonalButton(
                    stringResource(R.string.picker_author_add),
                    { showAdd = true },
                    icon = AppIcons.PersonAdd
                )
                PrimaryButton(
                    stringResource(R.string.author_pick),
                    { onSelect(sel) },
                    enabled = sel != -1L
                )
                CancelButton(onCancel)
            }
        }
    }

    if (showAdd) NameDialog(stringResource(R.string.author_form_new), stringResource(R.string.person_full_name), { showAdd = false }) { onCreate(it); showAdd = false }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OwnerPicker(
    members: List<String>,
    bookTitle: String,
    current: String,
    onSelect: (String) -> Unit,
    onCreate: (String) -> Unit,
    onCancel: () -> Unit
) {
    var sel by remember { mutableStateOf(current) }
    var showAdd by remember { mutableStateOf(false) }

    Scaffold(containerColor = Cream, topBar = { DetailTopBar(stringResource(R.string.owner_title), onCancel) }) { pad ->
        Column(
            Modifier.padding(pad)
        ) {
            LazyColumn(Modifier.weight(1f)) {
                item {
                    Column(
                        Modifier.padding(Dimens.ScreenPadding)
                    ) {
                        Text(
                            stringResource(R.string.owner_question),
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            if (bookTitle.isBlank()) stringResource(R.string.owner_subtitle)
                            else stringResource(R.string.owner_subtitle_book, bookTitle),
                            color = Muted
                        )
                    }
                }
                items(members) { name ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { sel = name }
                            .padding(horizontal = Dimens.ScreenPadding, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Avatar(null, name, 52.dp)
                        Spacer(Modifier.width(16.dp))
                        Column(
                            Modifier.weight(1f)
                        ) {
                            Text(
                                name,
                                fontWeight = FontWeight.Medium
                            )
                            if (name == current) Text(
                                stringResource(R.string.owner_current),
                                style = MaterialTheme.typography.bodySmall,
                                color = Muted
                            )
                        }
                        RadioButton(
                            sel == name,
                            null,
                            colors = RadioButtonDefaults.colors(selectedColor = Olive)
                        )
                    }
                    HorizontalDivider(Modifier.padding(horizontal = Dimens.ScreenPadding), color = Line)
                }
                item {
                    Column(
                        Modifier.padding(Dimens.ScreenPadding),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        TonalButton(
                            stringResource(R.string.owner_add),
                            { showAdd = true },
                            icon = AppIcons.PersonAdd
                        )
                        Surface(
                            color = CardGray,
                            shape = Dimens.CardShape,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    AppIcons.Book,
                                    null,
                                    tint = Muted
                                )
                                Spacer(Modifier.width(12.dp))
                                Text(
                                    stringResource(R.string.owner_info),
                                    color = Muted,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            }
            Column(
                Modifier.padding(Dimens.ScreenPadding)
            ) {
                PrimaryButton(
                    stringResource(R.string.owner_confirm),
                    { onSelect(sel) },
                    enabled = sel.isNotBlank())
                CancelButton(onCancel)
            }
        }
    }

    if (showAdd) NameDialog(stringResource(R.string.family_new), stringResource(R.string.family_name), { showAdd = false }) { onCreate(it); showAdd = false }
}

@Composable
fun NameDialog(title: String, label: String, onDismiss: () -> Unit, onConfirm: (String) -> Unit) {
    var name by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { OutlinedTextField(
            name,
            { name = it },
            label = { Text(label) },
            singleLine = true) },
        confirmButton = {
            TextButton(
                { onConfirm(name.trim()) },
                enabled = name.isNotBlank()) {
                Text(
                    stringResource(R.string.action_add)
                )
            }
        },
        dismissButton = {
            TextButton(onDismiss) {
                Text(stringResource(R.string.action_cancel)
                )
            }
        },
        containerColor = Surface0
    )
}