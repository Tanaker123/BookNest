package com.example.booknest.ui.theme

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SortByAlpha
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.outlined.AddPhotoAlternate
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.LibraryBooks
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.ui.graphics.vector.ImageVector

object AppIcons {
    // навигация и действия
    val Back: ImageVector = Icons.AutoMirrored.Filled.ArrowBack
    val Add: ImageVector = Icons.Filled.Add
    val Edit: ImageVector = Icons.Filled.Edit
    val Clear: ImageVector = Icons.Filled.Clear
    val Check: ImageVector = Icons.Filled.Check
    val Search: ImageVector = Icons.Filled.Search
    val Filter: ImageVector = Icons.Filled.Tune
    val Sort: ImageVector = Icons.Filled.SortByAlpha
    val ChevronRight: ImageVector = Icons.Filled.ChevronRight
    val ArrowDown: ImageVector = Icons.Filled.KeyboardArrowDown

    // вкладки нижней панели
    val Authors: ImageVector = Icons.Outlined.People
    val Library: ImageVector = Icons.Outlined.LibraryBooks
    val Bookmark: ImageVector = Icons.Outlined.BookmarkBorder

    // содержимое
    val Book: ImageVector = Icons.Outlined.MenuBook
    val PersonAdd: ImageVector = Icons.Outlined.PersonAdd
    val AddPhoto: ImageVector = Icons.Outlined.AddPhotoAlternate
    val StarFilled: ImageVector = Icons.Filled.Star
    val StarEmpty: ImageVector = Icons.Outlined.StarBorder
}