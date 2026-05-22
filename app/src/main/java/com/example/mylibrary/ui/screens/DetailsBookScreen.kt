package com.example.mylibrary.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.mylibrary.ui.navigation.Screen
import com.example.mylibrary.viewmodel.BooksViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsBookScreen(
    navController: NavController,
    viewModel: BooksViewModel,
    bookId: Int
) {
    val bookFlow = remember(bookId) { viewModel.getBookById(bookId) }
    val book by bookFlow.collectAsState(initial = null)

    var rating by remember { mutableFloatStateOf(0f) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    // Синхронізуємо рейтинг при завантаженні
    LaunchedEffect(book) {
        book?.let { rating = it.rating }
    }

    if (book == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    val currentBook = book!!

    // Діалог підтвердження видалення
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Видалити книгу?") },
            text = { Text("Ви впевнені, що хочете видалити «${currentBook.title}»?") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.deleteBook(currentBook)
                    showDeleteDialog = false
                    navController.popBackStack()
                }) {
                    Text("Видалити", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Скасувати")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Деталі книги") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Назад")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        navController.navigate("${Screen.AddBook.route}?bookId=${currentBook.id}")
                    }) {
                        Icon(Icons.Default.Edit, "Редагувати")
                    }
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, "Видалити")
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
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Іконка книги
            Card(
                modifier = Modifier.size(120.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Icon(
                        Icons.Default.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            // Інформація
            Text(text = currentBook.title, style = MaterialTheme.typography.headlineSmall)
            Text(text = currentBook.author, style = MaterialTheme.typography.titleMedium)
            Text(
                text = "Рік видання: ${currentBook.year}",
                style = MaterialTheme.typography.bodyLarge
            )

            HorizontalDivider()

            // Оцінка
            Text("Оцінка: ${"%.1f".format(rating)} / 5", style = MaterialTheme.typography.titleMedium)

            // Зіркочки
            Row(horizontalArrangement = Arrangement.Center) {
                repeat(5) { index ->
                    val starValue = index + 1
                    RadioButton(
                        selected = rating.toInt() >= starValue,
                        onClick = { rating = starValue.toFloat() }
                    )
                }
            }

            Slider(
                value = rating,
                onValueChange = { rating = it },
                valueRange = 0f..5f,
                steps = 4,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    viewModel.updateRating(
                        id = currentBook.id,
                        title = currentBook.title,
                        author = currentBook.author,
                        year = currentBook.year,
                        rating = rating
                    )
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Зберегти оцінку та вийти")
            }
        }
    }
}