package com.example.movieapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.movieapp.ui.theme.screens.MovieDetailsScreen
import com.example.movieapp.ui.theme.screens.MoviesScreen


@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "movies_list") {

        composable("movies_list") {
            MoviesScreen(navController = navController)
        }

        composable(
            route = "movie_details/{movieId}",
            arguments = listOf(
                navArgument("movieId") { type = NavType.LongType },
            )
        ) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getLong("movieId") ?: 0
            MovieDetailsScreen(movieId = movieId)
        }
    }
}