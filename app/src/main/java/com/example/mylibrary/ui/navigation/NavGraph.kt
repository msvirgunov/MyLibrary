package com.example.mylibrary.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.mylibrary.model.Book
import com.example.mylibrary.ui.screens.AddBookScreen
import com.example.mylibrary.ui.screens.BooksListScreen
import com.example.mylibrary.ui.screens.DetailsBookScreen
import com.example.mylibrary.viewmodel.BooksViewModel

@Composable
fun SetupNavGraph(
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
                viewModel = viewModel,
                onAddBookClick = {
                    navController.navigate(Screen.AddBook.route)
                },
                onBookClick = { bookId ->
                    navController.navigate(Screen.Details.createRoute(bookId))
                }
            )
        }

        // 2. Екран додавання нової книги
        composable(route = Screen.AddBook.route) {
            AddBookScreen(
                bookId = null, // ID немає, бо це нова книга
                viewModel = viewModel,
                onSave = { title, author, year ->
                    viewModel.addBook(Book(title = title, author = author, year = year))
                    navController.popBackStack()
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }

        // 3. Екран деталей книги
        composable(
            route = Screen.Details.route,
            arguments = listOf(navArgument("bookId") { type = NavType.StringType })
        ) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getString("bookId") ?: ""
            DetailsBookScreen(
                bookId = bookId,
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                },
                onEdit = { id ->
                    // Перехід на той самий екран форми, але з ID для редагування
                    navController.navigate("edit_book/$id")
                }
            )
        }

        // 4. Екран редагування існуючої книги (використовує AddBookScreen)
        composable(
            route = "edit_book/{bookId}",
            arguments = listOf(navArgument("bookId") { type = NavType.StringType })
        ) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getString("bookId")
            AddBookScreen(
                bookId = bookId,
                viewModel = viewModel,
                onSave = { title, author, year ->
                    val book = viewModel.getBookById(bookId)
                    if (book != null) {
                        viewModel.updateBook(book.copy(title = title, author = author, year = year))
                    }
                    navController.popBackStack()
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }
    }
}