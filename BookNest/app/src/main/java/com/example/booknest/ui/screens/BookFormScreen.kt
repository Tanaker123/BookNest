package com.example.booknest.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.booknest.R
import com.example.booknest.data.*
import com.example.booknest.ui.components.*
import com.example.booknest.ui.theme.*
import com.example.booknest.viewmodel.*


private enum class Picker { NONE, AUTHOR, OWNER }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookFormScreen(
    vm: LibraryViewModel,
    bookId: Long,
    presetAuthorId: Long,
    plan: Boolean,
    onDone: () -> Unit
) {
    val authorsAll by vm.authorsWithCount.collectAsState()
    val family by vm.family.collectAsState()
    val existing by vm.book(bookId).collectAsState(null)
    val isNew = bookId == -1L
    val genres = stringArrayResource(R.array.genres).toList()

    var authorId by remember { mutableStateOf(presetAuthorId) }
    var title by remember { mutableStateOf("") }
    var cover by remember { mutableStateOf<String?>(null) }
    var genre by remember { mutableStateOf<String?>(null) }
    var year by remember { mutableStateOf("") }
    var status by remember { mutableStateOf(ReadingStatus.PLANNED) }
    var hasCopy by remember { mutableStateOf(!plan) }
    var owner by remember { mutableStateOf("") }
    var pagesRead by remember { mutableStateOf("") }
    var pagesTotal by remember { mutableStateOf("") }
    var rating by remember { mutableStateOf<Int?>(null) }
    var review by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var picker by remember { mutableStateOf(Picker.NONE) }
    var loaded by remember { mutableStateOf(isNew) }

    LaunchedEffect(existing) {
        existing?.book?.let {
            if (!loaded) {
                authorId = it.authorId; title = it.title; cover = it.coverPath; genre = it.genre
                year = it.year?.toString().orEmpty(); status = it.status; hasCopy = it.hasPhysicalCopy
                owner = it.owner.orEmpty(); pagesRead = it.pagesRead?.toString().orEmpty()
                pagesTotal = it.pagesTotal?.toString().orEmpty(); rating = it.rating
                review = it.review; notes = it.notes; loaded = true
            }
        }
    }

    val pickCover = rememberImagePicker { cover = it }
    BackHandler(enabled = picker != Picker.NONE) { picker = Picker.NONE }

    when (picker) {
        Picker.AUTHOR -> AuthorPicker(
            authors = authorsAll, bookTitle = title, selected = authorId,
            onSelect = { authorId = it; picker = Picker.NONE },
            onCreate = { name -> vm.saveAuthor(Author(fullName = name)) { id -> authorId = id; picker = Picker.NONE } },
            onCancel = { picker = Picker.NONE }
        )
        Picker.OWNER -> OwnerPicker(
            members = family, bookTitle = title, current = owner,
            onSelect = { owner = it; picker = Picker.NONE },
            onCreate = { vm.addFamilyMember(it) },
            onCancel = { picker = Picker.NONE }
        )
        Picker.NONE -> {
            val yearOk = year.isBlank() || year.toIntOrNull()?.let { it in 0..2100 } == true
            val canSave = title.isNotBlank() && authorId != -1L && yearOk
            val authorName = authorsAll.firstOrNull { it.author.id == authorId }?.author?.fullName

            Scaffold(
                containerColor = Cream,
                topBar = {
                    DetailTopBar(
                        stringResource(
                            when {
                                !isNew -> R.string.book_form_edit
                                plan -> R.string.book_form_plan
                                else -> R.string.book_form_new
                            }
                        ), onDone
                    )
                }
            ) { pad ->
                Column(
                    modifier = Modifier
                        .padding(pad)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = Dimens.ScreenPadding),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        stringResource(R.string.required_fields),
                        style = MaterialTheme.typography.bodySmall,
                        color = Muted
                    )
                    Surface(
                        onClick = pickCover,
                        color = CardGray,
                        shape = Dimens.CardShape,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Cover(cover, 70.dp, 100.dp)
                            Spacer(Modifier.width(16.dp))
                            Column {
                                Text(
                                    stringResource(R.string.book_add_cover),
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    stringResource(R.string.book_pick_image),
                                    color = Olive,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }

                    FormField(
                        stringResource(R.string.book_title_required),
                        title, { title = it },
                        placeholder = stringResource(if (plan) R.string.book_title_hint_plan else R.string.book_title_hint)
                    )

                    SelectField(
                        stringResource(R.string.book_author_required),
                        authorName,
                        stringResource(R.string.book_author_placeholder),
                        { picker = Picker.AUTHOR },
                        hint = if (isNew && presetAuthorId != -1L) stringResource(R.string.book_author_hint_preset) else null
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        DropdownSelect(
                            stringResource(R.string.book_genre),
                            genre,
                            stringResource(R.string.book_genre_placeholder),
                            genres,
                            { genre = it },
                            Modifier.weight(1.3f)
                        )
                        FormField(
                            stringResource(R.string.book_year),
                            year,
                            { year = it.filter(Char::isDigit).take(4) },
                            Modifier.weight(1f),
                            placeholder = stringResource(R.string.book_year_hint),
                            error = !yearOk,
                            keyboardType = KeyboardType.Number
                        )
                    }

                    HorizontalDivider(color = Line)
                    Text(
                        stringResource(R.string.book_status),
                        style = MaterialTheme.typography.labelLarge,
                        color = Muted
                    )
                    listOf(
                        listOf(ReadingStatus.PLANNED, ReadingStatus.READING),
                        listOf(ReadingStatus.READ, ReadingStatus.ABANDONED)
                    ).forEach { rowItems ->
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            rowItems.forEach { s ->
                                StatusOption(stringResource(s.labelRes()), status == s, {
                                    status = s
                                    if (s != ReadingStatus.PLANNED) hasCopy = true
                                }, Modifier.weight(1f))
                            }
                        }
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            Modifier.weight(1f)
                        ) {
                            Text(
                                stringResource(R.string.book_has_copy),
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                stringResource(if (hasCopy) R.string.book_has_copy_on else R.string.book_has_copy_off),
                                style = MaterialTheme.typography.bodySmall,
                                color = Muted
                            )
                        }
                        Switch(
                            hasCopy,
                            { hasCopy = it },
                            enabled = status == ReadingStatus.PLANNED,
                            colors = SwitchDefaults.colors(checkedTrackColor = Olive)
                        )
                    }

                    if (hasCopy) {
                        SelectField(
                            stringResource(R.string.book_owner),
                            owner.ifBlank { null },
                            stringResource(R.string.book_owner_placeholder),
                            { picker = Picker.OWNER },
                            hint = stringResource(R.string.book_owner_hint)
                        )
                        HorizontalDivider(color = Line)
                        Text(
                            stringResource(R.string.book_progress),
                            style = MaterialTheme.typography.labelLarge,
                            color = Muted
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            FormField(
                                stringResource(R.string.book_pages_read),
                                pagesRead,
                                { pagesRead = it.filter(Char::isDigit).take(5) },
                                Modifier.weight(1f),
                                placeholder = "0",
                                keyboardType = KeyboardType.Number
                            )
                            FormField(
                                stringResource(R.string.book_pages_total),
                                pagesTotal,
                                { pagesTotal = it.filter(Char::isDigit).take(5) },
                                Modifier.weight(1f),
                                placeholder = stringResource(R.string.book_pages_total_hint),
                                keyboardType = KeyboardType.Number
                            )
                        }
                        Text(
                            stringResource(R.string.book_rating),
                            style = MaterialTheme.typography.labelLarge,
                            color = Muted
                        )
                        RatingStars(rating, { rating = it })
                        Text(
                            if (rating == null) stringResource(R.string.book_rating_none) else stringResource(R.string.book_rating_selected, rating ?: 0),
                            style = MaterialTheme.typography.bodySmall,
                            color = Muted
                        )
                        FormField(
                            stringResource(R.string.book_review),
                            review,
                            { review = it },
                            singleLine = false,
                            minLines = 4,
                            placeholder = stringResource(R.string.book_review_hint)
                        )
                    } else {
                        Surface(
                            color = Blush,
                            shape = Dimens.FieldShape,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                Modifier.padding(14.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    AppIcons.Bookmark,
                                    null,
                                    tint = Terracotta
                                )
                                Spacer(Modifier.width(12.dp))
                                Text(
                                    stringResource(R.string.book_plan_info),
                                    color = Terracotta,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }

                    FormField(
                        stringResource(R.string.book_notes),
                        notes,
                        { notes = it },
                        singleLine = false,
                        minLines = 4,
                        placeholder = stringResource(if (hasCopy) R.string.book_notes_hint else R.string.book_notes_hint_plan)
                    )

                    PrimaryButton(
                        stringResource(if (hasCopy) R.string.book_save else R.string.book_save_plan),
                        onClick = {
                            val total = pagesTotal.toIntOrNull()
                            var read = pagesRead.toIntOrNull()
                            if (status == ReadingStatus.READ && total != null && read == null) read = total
                            vm.saveBook(
                                Book(
                                    id = if (isNew) 0 else bookId, authorId = authorId, title = title.trim(),
                                    coverPath = cover, genre = genre, year = year.toIntOrNull(),
                                    status = status, hasPhysicalCopy = hasCopy,
                                    owner = if (hasCopy) owner.trim().ifBlank { null } else null,
                                    pagesRead = if (hasCopy) read else null,
                                    pagesTotal = if (hasCopy) total else null,
                                    rating = if (hasCopy) rating else null,
                                    review = if (hasCopy) review.trim() else "",
                                    notes = notes.trim()
                                )
                            )
                            onDone()
                        },
                        enabled = canSave
                    )
                    CancelButton(onDone)
                    Spacer(Modifier.height(8.dp))
                }
            }
        }
    }
}