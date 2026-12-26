package com.example.booknest.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.example.booknest.ui.navigation.Routes
import com.example.booknest.ui.theme.*
import com.example.booknest.viewmodel.*


@Composable
fun AuthorsScreen(
    vm: LibraryViewModel,
    onTab: (String) -> Unit,
    onAuthor: (Long) -> Unit,
    onAdd: () -> Unit
) {
    val authors by vm.authors.collectAsState()
    val all by vm.authorsWithCount.collectAsState()
    val query by vm.authorQuery.collectAsState()

    TabScaffold(Routes.AUTHORS, onTab) { pad ->
        Column(
            modifier = Modifier
                .padding(pad)
        ) {
            ScreenHeader(stringResource(R.string.authors_title), onAdd)
            Spacer(Modifier.height(12.dp))
            SearchPill(
                query,
                stringResource(R.string.search_author_hint),
                { vm.authorQuery.value = it },
                Modifier.padding(horizontal = Dimens.ScreenPadding)
            )
            Spacer(Modifier.height(8.dp))
            when {
                all.isEmpty() -> EmptyState(
                    AppIcons.PersonAdd,
                    stringResource(R.string.authors_empty_title),
                    stringResource(R.string.authors_empty_text),
                    stringResource(R.string.authors_empty_button),
                    onAdd, Modifier.weight(1f).fillMaxWidth()
                )
                authors.isEmpty() -> Text(
                    stringResource(R.string.authors_not_found),
                    Modifier.padding(Dimens.ScreenPadding),
                    color = Muted
                )
                else -> LazyColumn {
                    items(authors, key = { it.author.id }) { (a, count) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onAuthor(a.id) }
                                .padding(horizontal = Dimens.ScreenPadding, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Avatar(a.photoPath, a.fullName, 56.dp)
                            Spacer(Modifier.width(16.dp))
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    a.fullName,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    booksText(count),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Muted
                                )
                            }
                            Icon(
                                AppIcons.ChevronRight,
                                null,
                                tint = Muted
                            )
                        }
                        HorizontalDivider(Modifier.padding(horizontal = Dimens.ScreenPadding), color = Line)
                    }
                }
            }
        }
    }
}

@Composable
fun AuthorDetailScreen(
    vm: LibraryViewModel,
    id: Long,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onBook: (Long) -> Unit,
    onAddBook: () -> Unit
) {
    val author by vm.author(id).collectAsState(null)
    val books by vm.booksOf(id).collectAsState(emptyList())

    Scaffold(
        containerColor = Cream,
        topBar = {
            DetailTopBar(
                stringResource(R.string.author_title),
                onBack
            ) {
                IconButton(onEdit) {
                    Icon(
                        AppIcons.Edit,
                        stringResource(R.string.cd_edit)
                    )
                }
            }
        }
    ) { pad ->
        Column(
            modifier = Modifier
                .padding(pad)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(8.dp))
            Avatar(author?.photoPath, author?.fullName.orEmpty(), 112.dp)
            Spacer(Modifier.height(12.dp))
            Text(
                author?.fullName.orEmpty(),
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(horizontal = Dimens.ScreenPadding)
            )
            Text(
                booksText(books.size),
                color = Muted
            )
            Spacer(Modifier.height(16.dp))
            PrimaryButton(
                stringResource(R.string.author_add_book),
                onAddBook,
                Modifier.padding(horizontal = Dimens.ScreenPadding),
                icon = AppIcons.Add
            )
            Spacer(Modifier.height(8.dp))
            books.forEach { BookRow(it) { onBook(it.book.id) } }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
fun AuthorFormScreen(
    vm: LibraryViewModel,
    id: Long,
    onDone: () -> Unit
) {
    val existing by vm.author(id).collectAsState(null)
    var name by remember { mutableStateOf("") }
    var photo by remember { mutableStateOf<String?>(null) }
    var loaded by remember { mutableStateOf(id == -1L) }
    LaunchedEffect(existing) {
        existing?.let {
            if (!loaded) {
                name = it.fullName; photo = it.photoPath; loaded = true
            }
        }
    }
    val pick = rememberImagePicker { photo = it }

    Scaffold(
        containerColor = Cream,
        topBar = { DetailTopBar(stringResource(if (id == -1L) R.string.author_form_new else R.string.author_form_edit), onDone) }
    ) { pad ->
        Column(
            modifier = Modifier
                .padding(pad)
                .padding(horizontal = Dimens.ScreenPadding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(24.dp))
            Avatar(photo, name, 128.dp, Modifier.clickable { pick() })
            TextButton(pick) {
                Icon(
                    AppIcons.AddPhoto,
                    null
                );
                Spacer(Modifier.width(8.dp))
                Text(
                    stringResource(R.string.author_pick_photo),
                    fontWeight = FontWeight.Medium
                )
            }
            Text(
                stringResource(R.string.author_photo_optional),
                style = MaterialTheme.typography.bodySmall,
                color = Muted
            )
            Spacer(Modifier.height(32.dp))
            FormField(
                stringResource(R.string.author_full_name_required),
                name, { name = it },
                Modifier.fillMaxWidth(),
                placeholder = stringResource(R.string.author_full_name_hint)
            )
            Spacer(Modifier.height(32.dp))
            PrimaryButton(
                stringResource(R.string.author_save), {
                vm.saveAuthor(Author(if (id == -1L) 0 else id, name.trim(), photo))
                onDone()
            }, enabled = name.isNotBlank())
            CancelButton(onDone)
        }
    }
}