package com.example.mylibrary.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mylibrary.ui.theme.MainBlue
import com.example.mylibrary.viewmodel.BooksViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BooksListScreen(viewModel: BooksViewModel, onAddBookClick: () -> Unit, onBookClick: (String) -> Unit) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Моя бібліотека", color = Color.White, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = MainBlue)
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddBookClick, containerColor = MainBlue, contentColor = Color.White) {
                Icon(Icons.Default.Add, "Додати")
            }
        }
    ) { padding ->
        val books = viewModel.books
        if (books.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("Бібліотека порожня", color = Color.Gray)
            }
        } else {
            LazyColumn(Modifier.fillMaxSize().padding(padding)) {
                items(books) { book ->
                    Card(
                        Modifier.fillMaxWidth().padding(8.dp).clickable { onBookClick(book.id) },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(50.dp).background(MainBlue, RoundedCornerShape(8.dp)))
                            Spacer(Modifier.width(16.dp))
                            Column {
                                Text(book.title, fontWeight = FontWeight.Bold)
                                Text(book.author, color = Color.Gray)
                                Text("⭐".repeat(book.rating))
                            }
                        }
                    }
                }
            }
        }
    }
}