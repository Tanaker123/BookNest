package com.example.booknest.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.booknest.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class BookFilters(
    val query: String = "",
    val status: ReadingStatus? = null,
    val genre: String? = null,
    val owner: String? = null,
    val sortDesc: Boolean = false
) {
    val isActive get() = query.isNotBlank() || status != null || genre != null || owner != null
}

class LibraryViewModel(db: AppDatabase) : ViewModel() {
    private val authorDao = db.authorDao()
    private val bookDao = db.bookDao()
    private val familyDao = db.familyDao()
    private val eager = SharingStarted.WhileSubscribed(5000)

    val authorQuery = MutableStateFlow("")
    private val allAuthors = authorDao.observeAll()

    val authorsWithCount: StateFlow<List<AuthorWithCount>> =
        allAuthors.stateIn(viewModelScope, eager, emptyList())

    val authors: StateFlow<List<AuthorWithCount>> =
        combine(allAuthors, authorQuery) { list, q ->
            list.filter {
                it.author.fullName.contains(
                    q.trim(),
                    ignoreCase = true
                )
            }
        }.stateIn(viewModelScope, eager, emptyList())

    fun author(id: Long): Flow<Author?> = authorDao.observe(id)

    fun saveAuthor(author: Author, onDone: (Long) -> Unit = {}) = viewModelScope.launch {
        val id = if (author.id == 0L)
            authorDao.insert(author)
        else {
            authorDao.update(author); author.id
        }
        onDone(id)
    }

    val family: StateFlow<List<String>> =
        familyDao.observeAll().map { l -> l.map { it.name } }.stateIn(viewModelScope, eager, emptyList())

    fun addFamilyMember(name: String) = viewModelScope.launch {
        if (name.isNotBlank()) familyDao.insert(FamilyMember(name = name.trim()))
    }

    val filters = MutableStateFlow(BookFilters())

    private val allItems: StateFlow<List<BookItem>> =
        combine(bookDao.observeAll(), allAuthors) { books, authors ->
            val names = authors.associate { it.author.id to it.author.fullName }
            books.map { BookItem(it, names[it.authorId].orEmpty()) }
        }.stateIn(viewModelScope, eager, emptyList())

    val totalBooks: StateFlow<Int> = allItems.map { it.size }.stateIn(viewModelScope, eager, 0)

    val filteredBooks: StateFlow<List<BookItem>> =
        combine(allItems, filters) { items, f ->
            val result = items.filter { (b, author) ->
                (f.query.isBlank() || b.title.contains(f.query.trim(), true) ||
                        author.contains(f.query.trim(), true)) &&
                        (f.status == null || b.status == f.status) &&
                        (f.genre == null || b.genre == f.genre) &&
                        (f.owner == null || b.owner == f.owner)
            }.sortedBy { it.book.title.lowercase() }
            if (f.sortDesc)
                result.reversed()
            else
                result
        }.stateIn(viewModelScope, eager, emptyList())

    val purchases: StateFlow<List<BookItem>> =
        allItems.map { l -> l.filter { !it.book.hasPhysicalCopy } }
            .stateIn(viewModelScope, eager, emptyList())

    val genres: StateFlow<List<String>> =
        allItems.map { l -> l.mapNotNull { it.book.genre?.takeIf(String::isNotBlank) }.distinct().sorted() }
            .stateIn(viewModelScope, eager, emptyList())

    fun booksOf(authorId: Long): Flow<List<BookItem>> =
        allItems.map { l -> l.filter { it.book.authorId == authorId } }

    fun book(id: Long): Flow<BookItem?> =
        combine(bookDao.observe(id), allAuthors) { b, authors ->
            b?.let { bk ->
                BookItem(bk, authors.firstOrNull { it.author.id == bk.authorId }?.author?.fullName.orEmpty())
            }
        }

    fun saveBook(book: Book) = viewModelScope.launch {
        if (book.id == 0L)
            bookDao.insert(book)
        else
            bookDao.update(book)
    }

    fun deleteBook(book: Book) = viewModelScope.launch { bookDao.delete(book) }

    fun resetFilters() {
        filters.value = BookFilters(sortDesc = filters.value.sortDesc)
    }

    class Factory(private val db: AppDatabase) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>) = LibraryViewModel(db) as T
    }
}