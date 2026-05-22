package com.example.mylibrary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.mylibrary.data.local.AppDatabase
import com.example.mylibrary.data.repository.BookRepository
import com.example.mylibrary.ui.navigation.NavGraph
import com.example.mylibrary.ui.theme.MyLibraryTheme
import com.example.mylibrary.viewmodel.BooksViewModel
import com.example.mylibrary.viewmodel.BooksViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyLibraryTheme {
                val navController = rememberNavController()

                // 1. Ініціалізуємо базу даних Room (AppDatabase)
                val database = Room.databaseBuilder(
                    applicationContext,
                    AppDatabase::class.java,
                    "book_database" // Назва файлу бази даних на пристрої
                ).build()

                // 2. Створюємо репозиторій, передаючи туди Dao з бази даних
                val repository = BookRepository(database.bookDao())

                // 3. Передаємо готовий репозиторій у вашу фабрику
                val booksViewModel: BooksViewModel = viewModel(
                    factory = BooksViewModelFactory(repository)
                )

                NavGraph(
                    navController = navController,
                    viewModel = booksViewModel
                )
            }
        }
    }
}