package com.example.mylibrary.model

import java.util.UUID

data class Book(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val author: String,
    val year: Int,
    var rating: Int = 0
)