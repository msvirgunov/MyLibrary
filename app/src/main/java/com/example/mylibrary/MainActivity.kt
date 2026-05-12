package com.example.mylibrary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.navigation.compose.rememberNavController
import com.example.mylibrary.ui.navigation.SetupNavGraph
import com.example.mylibrary.viewmodel.BooksViewModel
import com.example.mylibrary.ui.theme.MyLibraryTheme // Замініть на назву вашої теми

class MainActivity : ComponentActivity() {
    // Створюємо ViewModel один раз на рівні Activity
    private val booksViewModel: BooksViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyLibraryTheme {
                // Створюємо контролер навігації
                val navController = rememberNavController()
                // Запускаємо наш граф навігації
                SetupNavGraph(
                    navController = navController,
                    viewModel = booksViewModel
                )
            }
        }
    }
}