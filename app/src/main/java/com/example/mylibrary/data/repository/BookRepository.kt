package com.example.mylibrary.data.repository

import com.example.mylibrary.data.local.BookDao
import com.example.mylibrary.data.local.BookEntity

class BookRepository(private val bookDao: BookDao) {

    val books = bookDao.getAllBooks()

    fun getBookById(id: Int) = bookDao.getBookById(id)

    suspend fun addBook(book: BookEntity) {
        bookDao.insertBook(book)
    }

    suspend fun updateBook(book: BookEntity) {
        bookDao.updateBook(book)
    }

    suspend fun deleteBook(book: BookEntity) {
        bookDao.deleteBook(book)
    }
}