package com.example.oraimunka.data.remote

import com.example.oraimunka.data.remote.dto.MovieDto
import com.example.oraimunka.data.remote.dto.SearchMovieDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MovieApi {
    @GET("api/movie")
    suspend fun getPopularMovies(
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 30,
    ): List<SearchMovieDto>

    @GET("api/movie/search")
    suspend fun searchMovies(
        @Query("title") title: String,
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 30,
    ): List<SearchMovieDto>

    @GET("api/movie/{id}")
    suspend fun getMovieById(
        @Path("id") id: Int,
    ): MovieDto
}

