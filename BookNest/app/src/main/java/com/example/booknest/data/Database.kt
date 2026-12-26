package com.example.booknest.data

import androidx.room.*
import android.content.Context
import kotlinx.coroutines.flow.Flow

@Dao
interface AuthorDao {
    @Query(
        "SELECT a.*, COUNT(b.id) AS bookCount FROM authors a " +
                "LEFT JOIN books b ON b.authorId = a.id GROUP BY a.id ORDER BY a.fullName"
    )
    fun observeAll(): Flow<List<AuthorWithCount>>

    @Query("SELECT * FROM authors WHERE id = :id")
    fun observe(id: Long): Flow<Author?>

    @Insert
    suspend fun insert(author: Author): Long

    @Update
    suspend fun update(author: Author)
}

@Dao
interface BookDao {
    @Query("SELECT * FROM books ORDER BY title")
    fun observeAll(): Flow<List<Book>>

    @Query("SELECT * FROM books WHERE id = :id")
    fun observe(id: Long): Flow<Book?>

    @Insert
    suspend fun insert(book: Book): Long

    @Update
    suspend fun update(book: Book)

    @Delete
    suspend fun delete(book: Book)
}

@Dao
interface FamilyDao {
    @Query("SELECT * FROM family_members ORDER BY name")
    fun observeAll(): Flow<List<FamilyMember>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(member: FamilyMember): Long
}

@Database(
    entities = [Author::class, Book::class, FamilyMember::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun authorDao(): AuthorDao
    abstract fun bookDao(): BookDao
    abstract fun familyDao(): FamilyDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun get(context: Context): AppDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(
                context.applicationContext, AppDatabase::class.java, "booknest.db"
            )
                .fallbackToDestructiveMigration(dropAllTables = true)
                .build().also { instance = it }
        }
    }
}