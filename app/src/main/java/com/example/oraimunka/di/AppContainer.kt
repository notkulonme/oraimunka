package com.example.oraimunka.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.oraimunka.data.remote.NetworkModule
import com.example.oraimunka.data.repository.MovieRepository
import com.example.oraimunka.data.repository.MovieRepositoryImpl
import com.example.oraimunka.ui.movies.MovieDetailsViewModel
import com.example.oraimunka.ui.movies.MovieListViewModel

object AppContainer {
    val movieRepository: MovieRepository by lazy {
        MovieRepositoryImpl(NetworkModule.movieApi)
    }
}

object AppViewModelFactory : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {

            modelClass.isAssignableFrom(MovieListViewModel::class.java) -> {
                MovieListViewModel(AppContainer.movieRepository) as T
            }

            modelClass.isAssignableFrom(MovieDetailsViewModel::class.java) -> {
                MovieDetailsViewModel(AppContainer.movieRepository) as T
            }

            else -> error("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}

