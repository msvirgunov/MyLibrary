package com.example.mylibrary.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.mylibrary.ui.screens.AddBookScreen
import com.example.mylibrary.ui.screens.BooksListScreen
import com.example.mylibrary.ui.screens.DetailsBookScreen
import com.example.mylibrary.viewmodel.BooksViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: BooksViewModel
) {
    NavHost(
        navController = navController,
        // Початковий екран — список книг
        startDestination = Screen.BooksList.route
    ) {

        // 1. Екран списку книг
        composable(route = Screen.BooksList.route) {
            BooksListScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        // 2. Екран додавання нової книги
        composable(route = Screen.AddBook.route) {
            AddBookScreen(
                navController = navController,
                viewModel = viewModel,
                bookId = null // Передаємо null, бо це нова книга
            )
        }

        // 3. Екран деталей книги (передаємо ID як Int)
        composable(
            route = "${Screen.Details.route}/{bookId}",
            arguments = listOf(navArgument("bookId") { type = NavType.IntType })
        ) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getInt("bookId") ?: 0
            DetailsBookScreen(
                navController = navController,
                viewModel = viewModel,
                bookId = bookId
            )
        }

        // 4. Екран редагування книги (використовує той самий AddBookScreen, але з ID)

        composable(
            route = "${Screen.AddBook.route}?bookId={bookId}",
            arguments = listOf(
                navArgument("bookId") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getInt("bookId")
            // Якщо bookId не передано або він дефолтний (-1), вважаємо його за null
            val finalBookId = if (bookId == null || bookId == -1) null else bookId

            AddBookScreen(
                navController = navController,
                viewModel = viewModel,
                bookId = finalBookId
            )
        }
    }
}