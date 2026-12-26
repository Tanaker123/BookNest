package com.example.booknest.ui.navigation

object Routes {
    const val AUTHORS = "authors"
    const val BOOKS = "books"
    const val PURCHASES = "purchases"

    const val AUTHOR = "author/{id}"
    const val AUTHOR_FORM = "authorForm?id={id}"
    const val BOOK = "book/{id}"
    const val BOOK_FORM = "bookForm?bookId={bookId}&authorId={authorId}&plan={plan}"

    fun author(id: Long) = "author/$id"
    fun authorForm(id: Long = -1L) = "authorForm?id=$id"
    fun book(id: Long) = "book/$id"
    fun bookForm(bookId: Long = -1L, authorId: Long = -1L, plan: Boolean = false) =
        "bookForm?bookId=$bookId&authorId=$authorId&plan=${if (plan) 1 else 0}"
}