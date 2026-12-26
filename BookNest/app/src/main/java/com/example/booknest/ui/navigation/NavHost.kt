package com.example.booknest.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.booknest.ui.screens.AuthorDetailScreen
import com.example.booknest.ui.screens.AuthorFormScreen
import com.example.booknest.ui.screens.AuthorsScreen
import com.example.booknest.ui.screens.BookDetailScreen
import com.example.booknest.ui.screens.BookFormScreen
import com.example.booknest.ui.screens.BooksScreen
import com.example.booknest.ui.screens.PurchasesScreen
import com.example.booknest.viewmodel.LibraryViewModel

@Composable
fun BookNestNavHost(vm: LibraryViewModel) {
    val nav = rememberNavController()
    val long = { name: String -> navArgument(name) { type = NavType.LongType; defaultValue = -1L } }
    val goTab = { route: String ->
        nav.navigate(route) {
            popUpTo(Routes.AUTHORS)
            launchSingleTop = true
        }
    }

    NavHost(nav, startDestination = Routes.AUTHORS) {
        composable(Routes.AUTHORS) {
            AuthorsScreen(
                vm, goTab,
                onAuthor = { nav.navigate(Routes.author(it)) },
                onAdd = { nav.navigate(Routes.authorForm()) }
            )
        }
        composable(Routes.BOOKS) {
            BooksScreen(
                vm, goTab,
                onBook = { nav.navigate(Routes.book(it)) },
                onAdd = { nav.navigate(Routes.bookForm()) }
            )
        }
        composable(Routes.PURCHASES) {
            PurchasesScreen(
                vm, goTab,
                onBook = { nav.navigate(Routes.book(it)) },
                onAdd = { nav.navigate(Routes.bookForm(plan = true)) }
            )
        }

        composable(Routes.AUTHOR, listOf(long("id"))) {
            val id = it.arguments!!.getLong("id")
            AuthorDetailScreen(
                vm, id, nav::popBackStack,
                onEdit = { nav.navigate(Routes.authorForm(id)) },
                onBook = { b -> nav.navigate(Routes.book(b)) },
                onAddBook = { nav.navigate(Routes.bookForm(authorId = id)) }
            )
        }
        composable(Routes.AUTHOR_FORM, listOf(long("id"))) {
            AuthorFormScreen(vm, it.arguments!!.getLong("id"), nav::popBackStack)
        }

        composable(Routes.BOOK, listOf(long("id"))) {
            val id = it.arguments!!.getLong("id")
            BookDetailScreen(
                vm, id, nav::popBackStack,
                onEdit = { nav.navigate(Routes.bookForm(bookId = id)) }
            )
        }
        composable(
            Routes.BOOK_FORM,
            listOf(
                long("bookId"), long("authorId"),
                navArgument("plan") { type = NavType.IntType; defaultValue = 0 }
            )
        ) {
            BookFormScreen(
                vm,
                bookId = it.arguments!!.getLong("bookId"),
                presetAuthorId = it.arguments!!.getLong("authorId"),
                plan = it.arguments!!.getInt("plan") == 1,
                onDone = nav::popBackStack
            )
        }
    }
}