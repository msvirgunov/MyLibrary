package com.example.mylibrary.ui.navigation

sealed class Screen(val route: String) {
    object BooksList : Screen("books_list")
    object AddBook : Screen("add_book")
    object Details : Screen("details")
}

