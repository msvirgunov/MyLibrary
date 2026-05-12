package com.example.mylibrary.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mylibrary.model.Book
import com.example.mylibrary.viewmodel.BooksViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddBookScreen(
    bookId: String? = null,
    viewModel: BooksViewModel, // Додаємо ViewModel сюди
    onSave: (String, String, Int) -> Unit,
    onCancel: () -> Unit
) {
    // Шукаємо книгу, якщо передано ID
    val existingBook = remember(bookId) { viewModel.getBookById(bookId) }

    // Ініціалізуємо стани даними книги або порожніми рядками
    var title by remember { mutableStateOf(existingBook?.title ?: "") }
    var author by remember { mutableStateOf(existingBook?.author ?: "") }
    var year by remember { mutableStateOf(existingBook?.year?.toString() ?: "") }

    Scaffold(
        topBar = { TopAppBar(title = { Text(if (bookId == null) "Нова книга" else "Редагування") }) }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Назва") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = author, onValueChange = { author = it }, label = { Text("Автор") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = year, onValueChange = { year = it }, label = { Text("Рік") }, modifier = Modifier.fillMaxWidth())

            Button(
                onClick = { onSave(title, author, year.toIntOrNull() ?: 0) },
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
            ) {
                Text(if (bookId == null) "Додати" else "Зберегти зміни")
            }

            TextButton(onClick = onCancel, modifier = Modifier.fillMaxWidth()) {
                Text("Скасувати")
            }
        }
    }
}