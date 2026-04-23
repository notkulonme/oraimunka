package com.example.oraimunka.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.oraimunka.di.AppViewModelFactory
import com.example.oraimunka.ui.movies.MovieDetailsRoute
import com.example.oraimunka.ui.movies.MovieDetailsViewModel
import com.example.oraimunka.ui.movies.MovieListRoute
import com.example.oraimunka.ui.movies.MovieListViewModel

private object Destinations {
    const val LIST = "movies"
    const val DETAILS = "details/{movieId}"
    const val MOVIE_ID = "movieId"

    fun details(movieId: String): String = "details/$movieId"
}

@Composable
fun AppNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Destinations.LIST,
        modifier = modifier,
    ) {
        composable(route = Destinations.LIST) {
            val viewModel: MovieListViewModel = viewModel(factory = AppViewModelFactory)
            MovieListRoute(
                viewModel = viewModel,
                onMovieClick = { movieId -> navController.navigate(Destinations.details(movieId)) },
            )
        }

        composable(
            route = Destinations.DETAILS,
            arguments = listOf(navArgument(Destinations.MOVIE_ID) { type = NavType.StringType }),
        ) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getString(Destinations.MOVIE_ID).orEmpty()
            val viewModel: MovieDetailsViewModel = viewModel(factory = AppViewModelFactory)
            MovieDetailsRoute(
                movieId = movieId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
            )
        }
    }
}

