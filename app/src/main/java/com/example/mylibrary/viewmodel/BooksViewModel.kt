package com.example.mylibrary.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import com.example.mylibrary.data.local.BookEntity
import com.example.mylibrary.data.repository.BookRepository

class BooksViewModel(
    private val repository: BookRepository
) : ViewModel() {

    // Список книг як StateFlow
    val books = repository.books.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addBook(title: String, author: String, year: String) {
        viewModelScope.launch {
            repository.addBook(
                BookEntity(title = title, author = author, year = year)
            )
        }
    }

    fun updateBook(id: Int, title: String, author: String, year: String) {
        viewModelScope.launch {
            repository.updateBook(
                BookEntity(id = id, title = title, author = author, year = year)
            )
        }
    }

    fun updateRating(id: Int, title: String, author: String, year: String, rating: Float) {
        viewModelScope.launch {
            repository.updateBook(
                BookEntity(id = id, title = title, author = author, year = year, rating = rating)
            )
        }
    }

    fun deleteBook(book: BookEntity) {
        viewModelScope.launch {
            repository.deleteBook(book)
        }
    }

    fun getBookById(id: Int) = repository.getBookById(id)
}

// Фабрика для створення ViewModel з параметром
class BooksViewModelFactory(
    private val repository: BookRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BooksViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BooksViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}