package com.example.oraimunka.ui.movies

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.oraimunka.data.model.MovieDetails
import com.example.oraimunka.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class MovieDetailsUiState(
    val isLoading: Boolean = false,
    val movie: MovieDetails? = null,
    val errorMessage: String? = null,
)

class MovieDetailsViewModel(
    private val movieRepository: MovieRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(MovieDetailsUiState())
    val uiState: StateFlow<MovieDetailsUiState> = _uiState.asStateFlow()

    fun loadMovie(movieId: String) {
        val id = movieId.toIntOrNull()
        if (id == null) {
            _uiState.update {
                it.copy(isLoading = false, movie = null, errorMessage = "Invalid movie id")
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            movieRepository.getMovieDetails(id)
                .onSuccess { movie ->
                    _uiState.update { it.copy(isLoading = false, movie = movie) }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            movie = null,
                            errorMessage = throwable.message ?: "Failed to load movie",
                        )
                    }
                }
        }
    }
}

