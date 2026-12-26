package com.example.booknest.ui.components

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import com.example.booknest.R
import com.example.booknest.ui.navigation.Routes
import com.example.booknest.ui.theme.*

private data class TabItem(val route: String, @StringRes val label: Int, val icon: ImageVector)

private val Tabs = listOf(
    TabItem(Routes.AUTHORS, R.string.authors_title, AppIcons.Authors),
    TabItem(Routes.BOOKS, R.string.books_title, AppIcons.Library),
    TabItem(Routes.PURCHASES, R.string.tab_purchases, AppIcons.Bookmark)
)

@Composable
fun TabScaffold(
    current: String,
    onTab: (String) -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        containerColor = Cream,
        bottomBar = {
            NavigationBar(containerColor = Cream) {
                Tabs.forEach { t ->
                    NavigationBarItem(
                        selected = current == t.route, onClick = { onTab(t.route) },
                        icon = {
                            Icon(
                                t.icon,
                                null
                            )
                        },
                        label = {
                            Text(
                                stringResource(t.label)
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = OliveLight,
                            selectedIconColor = Olive,
                            selectedTextColor = Olive,
                            unselectedIconColor = Muted,
                            unselectedTextColor = Muted
                        )
                    )
                }
            }
        },
        content = content
    )
}