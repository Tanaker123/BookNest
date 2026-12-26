package com.example.booknest.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.booknest.R
import com.example.booknest.data.*
import com.example.booknest.ui.components.*
import com.example.booknest.ui.theme.*
import com.example.booknest.viewmodel.*


@Composable
fun BookDetailScreen(
    vm: LibraryViewModel,
    id: Long,
    onBack: () -> Unit,
    onEdit: () -> Unit
) {
    val item by vm.book(id).collectAsState(null)
    var confirmDelete by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = Cream,
        topBar = {
            DetailTopBar(
                stringResource(R.string.book_detail_title),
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
        val cur = item ?: return@Scaffold
        val b = cur.book
        Column(
            modifier = Modifier
                .padding(pad)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Dimens.ScreenPadding),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Surface(
                color = CardGray,
                shape = Dimens.CardShapeLarge,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    Modifier.padding(24.dp),
                    Alignment.Center) { Cover(b.coverPath, 150.dp, 220.dp) }
            }
            Text(
                b.title,
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                cur.authorName,
                color = Olive
            )
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusChip(b.status)
                val meta = listOfNotNull(b.genre, b.year?.toString()).joinToString(" · ")
                if (meta.isNotEmpty()) {
                    Spacer(Modifier.width(8.dp))
                    Text(
                        meta,
                        style = MaterialTheme.typography.bodySmall,
                        color = Muted
                    )
                }
            }

            val total = b.pagesTotal
            if (total != null && total > 0) {
                val read = (b.pagesRead ?: if (b.status == ReadingStatus.READ) total else 0).coerceIn(0, total)
                Surface(
                    color = OliveLight,
                    shape = Dimens.CardShape,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        Modifier.padding(16.dp)
                    ) {
                        Row {
                            Text(
                                stringResource(if (b.status == ReadingStatus.READ) R.string.progress_done else R.string.book_progress),
                                Modifier.weight(1f),
                                color = Olive
                            )
                            Text(
                                "${read * 100 / total}%",
                                color = Olive,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { read / total.toFloat() },
                            modifier = Modifier.fillMaxWidth().height(6.dp).clip(CircleShape),
                            color = Olive, trackColor = OliveTrack
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            stringResource(R.string.progress_pages,
                                read, total),
                            style = MaterialTheme.typography.bodySmall,
                            color = Muted
                        )
                    }
                }
            }

            if (b.rating != null) {
                Text(
                    stringResource(R.string.book_rating),
                    style = MaterialTheme.typography.labelLarge,
                    color = Muted
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RatingStars(b.rating, size = 28.dp)
                    Spacer(Modifier.width(12.dp))
                    Text(
                        stringResource(R.string.book_rating_of, b.rating ?: 0),
                        color = Terracotta
                    )
                }
            }

            if (b.review.isNotBlank()) {
                Surface(
                    color = CardGray,
                    shape = Dimens.CardShape,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        Modifier.padding(16.dp)
                    ) {
                        Text(
                            stringResource(R.string.book_review),
                            style = MaterialTheme.typography.labelMedium,
                            color = Muted
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(b.review)
                    }
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    AppIcons.Book,
                    null,
                    tint = Olive
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        stringResource(if (b.hasPhysicalCopy) R.string.book_has_copy else R.string.book_no_copy),
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        stringResource(if (b.hasPhysicalCopy) R.string.book_in_library else R.string.book_in_purchases),
                        style = MaterialTheme.typography.bodySmall,
                        color = Muted
                    )
                }
            }
            if (b.hasPhysicalCopy && !b.owner.isNullOrBlank()) {
                Surface(
                    color = CardGray,
                    shape = Dimens.CardShape,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Avatar(null, b.owner, 40.dp)
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                stringResource(R.string.book_owner),
                                style = MaterialTheme.typography.bodySmall,
                                color = Muted
                            )
                            Text(
                                b.owner,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            if (b.notes.isNotBlank()) {
                HorizontalDivider(color = Line)
                Text(
                    stringResource(R.string.book_notes),
                    style = MaterialTheme.typography.labelLarge,
                    color = Muted
                )
                Text(b.notes)
            }

            TonalButton(
                stringResource(R.string.book_edit),
                onEdit,
                icon = AppIcons.Edit
            )
            TextButton(
                { confirmDelete = true },
                Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(
                    stringResource(R.string.book_delete),
                    color = Terracotta
                )
            }
            Spacer(Modifier.height(16.dp))
        }
    }

    if (confirmDelete) AlertDialog(
        onDismissRequest = { confirmDelete = false },
        title = { Text(stringResource(R.string.book_delete_title)) },
        text = { Text(stringResource(R.string.book_delete_text)) },
        confirmButton = {
            TextButton({
                item?.book?.let(vm::deleteBook); confirmDelete = false; onBack()
            }) { Text(stringResource(R.string.action_delete), color = Terracotta) }
        },
        dismissButton = { TextButton({ confirmDelete = false }) { Text(stringResource(R.string.action_cancel)) } }
    )
}