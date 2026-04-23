package com.example.oraimunka.ui.movies

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.oraimunka.data.model.MovieSummary
import com.example.oraimunka.data.repository.MovieRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class MovieListUiState(
    val isLoading: Boolean = false,
    val query: String = "",
    val movies: List<MovieSummary> = emptyList(),
    val errorMessage: String? = null,
)

class MovieListViewModel(
    private val movieRepository: MovieRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(MovieListUiState(isLoading = true))
    val uiState: StateFlow<MovieListUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init {
        loadPopularMovies()
    }

    fun onQueryChange(query: String) {
        _uiState.update { it.copy(query = query, errorMessage = null) }
        searchJob?.cancel()

        searchJob = viewModelScope.launch {
            delay(300)
            if (query.isBlank()) {
                loadPopularMovies()
            } else {
                searchMovies(query)
            }
        }
    }

    fun retry() {
        if (_uiState.value.query.isBlank()) {
            loadPopularMovies()
        } else {
            searchMovies(_uiState.value.query)
        }
    }

    private fun loadPopularMovies() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            movieRepository.getMovies(size = 50)
                .onSuccess { movies ->
                    _uiState.update { it.copy(isLoading = false, movies = movies) }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = throwable.message ?: "Failed to load movies",
                        )
                    }
                }
        }
    }

    private fun searchMovies(query: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            movieRepository.searchMovies(query)
                .onSuccess { movies ->
                    _uiState.update { it.copy(isLoading = false, movies = movies) }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = throwable.message ?: "Search failed",
                        )
                    }
                }
        }
    }
}

