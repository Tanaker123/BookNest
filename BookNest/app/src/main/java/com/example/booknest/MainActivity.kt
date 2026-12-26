package com.example.booknest

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import android.os.Bundle
import com.example.booknest.data.AppDatabase
import com.example.booknest.ui.navigation.BookNestNavHost
import com.example.booknest.ui.theme.BookNestTheme
import com.example.booknest.viewmodel.LibraryViewModel

class MainActivity : ComponentActivity() {
    private val vm: LibraryViewModel by viewModels { LibraryViewModel.Factory(AppDatabase.get(this)) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BookNestTheme { BookNestNavHost(vm) } }
    }
}