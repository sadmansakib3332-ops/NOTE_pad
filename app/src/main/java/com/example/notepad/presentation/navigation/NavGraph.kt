package com.example.notepad.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.notepad.presentation.home.HomeScreen
import com.example.notepad.presentation.note.NoteScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Note : Screen("note?noteId={noteId}") {
        fun createRoute(noteId: Int = 0) = "note?noteId=$noteId"
    }
}

@Composable
fun NotepadApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToNote = { noteId ->
                    navController.navigate(Screen.Note.createRoute(noteId))
                }
            )
        }
        composable(
            route = Screen.Note.route,
            arguments = listOf(
                navArgument("noteId") {
                    type = NavType.IntType
                    defaultValue = 0
                }
            )
        ) {
            NoteScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
