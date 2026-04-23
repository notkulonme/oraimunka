package com.example.oraimunka.data.repository

import com.example.oraimunka.data.model.MovieDetails
import com.example.oraimunka.data.model.MovieSummary
import com.example.oraimunka.data.remote.MovieApi
import com.example.oraimunka.data.remote.dto.toModel
import retrofit2.HttpException

interface MovieRepository {
    suspend fun getMovies(page: Int = 0, size: Int = 30): Result<List<MovieSummary>>
    suspend fun searchMovies(query: String): Result<List<MovieSummary>>
    suspend fun getMovieDetails(id: Int): Result<MovieDetails>
}

class MovieRepositoryImpl(
    private val movieApi: MovieApi,
) : MovieRepository {
    override suspend fun getMovies(page: Int, size: Int): Result<List<MovieSummary>> {
        return runCatching {
            movieApi.getPopularMovies(page = page, size = size)
                .map { it.toModel() }
                .filter { it.id.isNotBlank() }
        }
    }

    override suspend fun searchMovies(query: String): Result<List<MovieSummary>> {
        return try {
            Result.success(
                movieApi.searchMovies(title = query)
                    .map { it.toModel() }
                    .filter { it.id.isNotBlank() },
            )
        } catch (httpException: HttpException) {
            if (httpException.code() == 404) {
                Result.success(emptyList())
            } else {
                Result.failure(httpException)
            }
        } catch (throwable: Throwable) {
            Result.failure(throwable)
        }
    }

    override suspend fun getMovieDetails(id: Int): Result<MovieDetails> {
        return runCatching {
            movieApi.getMovieById(id).toModel()
        }
    }
}

