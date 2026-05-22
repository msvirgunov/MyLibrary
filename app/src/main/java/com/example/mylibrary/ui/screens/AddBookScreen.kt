package com.example.mylibrary.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.mylibrary.viewmodel.BooksViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddBookScreen(
    navController: NavController,
    viewModel: BooksViewModel,
    bookId: Int? = null
) {
    val isEditMode = bookId != null

    var title by remember { mutableStateOf("") }
    var author by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") } // Залишаємо String для роботи з текстовим полем

    // Підписка на Flow
    val bookState by viewModel.getBookById(bookId ?: 0).collectAsState(initial = null)

    LaunchedEffect(bookState) {
        if (isEditMode && bookState != null) {
            bookState?.let { book ->
                title = book.title
                author = book.author
                // ВИПРАВЛЕННЯ: Конвертуємо Int з бази даних у String для відображення в полі
                year = book.year.toString()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditMode) "Редагувати книгу" else "Додати книгу") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Назад")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Назва книги") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = author,
                onValueChange = { author = it },
                label = { Text("Автор") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = year,
                onValueChange = { year = it },
                label = { Text("Рік видання") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    if (title.isNotBlank() && author.isNotBlank()) {
                        // Передаємо значення в методи (якщо ViewModel приймає String, передаємо year. Якщо Int — yearInt)
                        if (isEditMode && bookId != null) {
                            viewModel.updateBook(bookId, title, author, year)
                        } else {
                            viewModel.addBook(title, author, year)
                        }
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (isEditMode) "Зберегти зміни" else "Додати книгу")
            }
        }
    }
}