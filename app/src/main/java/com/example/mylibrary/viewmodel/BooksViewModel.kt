package com.example.mylibrary.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.mylibrary.model.Book

class BooksViewModel : ViewModel() {
    // Список порожній за замовчуванням
    private val _books = mutableStateListOf<Book>()
    val books: List<Book> get() = _books

    fun addBook(book: Book) {
        _books.add(book)
    }

    fun removeBook(bookId: String) {
        _books.removeAll { it.id == bookId }
    }

    fun updateBook(updatedBook: Book) {
        val index = _books.indexOfFirst { it.id == updatedBook.id }
        if (index != -1) {
            _books[index] = updatedBook
        }
    }

    fun getBookById(id: String?): Book? = _books.find { it.id == id }
}