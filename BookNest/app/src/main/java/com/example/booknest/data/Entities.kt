package com.example.booknest.data

import androidx.room.*

enum class ReadingStatus { PLANNED, READING, READ, ABANDONED }

@Entity(tableName = "authors")
data class Author(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val fullName: String,
    val photoPath: String? = null
)

@Entity(
    tableName = "family_members",
    indices = [Index(value = ["name"], unique = true)]
)
data class FamilyMember(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String
)

@Entity(
    tableName = "books",
    foreignKeys = [ForeignKey(
        entity = Author::class,
        parentColumns = ["id"],
        childColumns = ["authorId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("authorId")]
)
data class Book(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val authorId: Long,
    val title: String,
    val coverPath: String? = null,
    val genre: String? = null,
    val year: Int? = null,
    val status: ReadingStatus = ReadingStatus.PLANNED,
    val hasPhysicalCopy: Boolean = true,
    val owner: String? = null,
    val pagesRead: Int? = null,
    val pagesTotal: Int? = null,
    val rating: Int? = null,              // 1..5
    val review: String = "",
    val notes: String = ""
)

data class AuthorWithCount(
    @Embedded val author: Author,
    val bookCount: Int
)

data class BookItem(val book: Book, val authorName: String)