package com.example.oraimunka.data.remote.dto

data class SearchMovieDto(
    val id: String? = null,
    val name: String? = null,
    val posterPath: String? = null,
    val genres: List<GenreDto>? = null,
    val releaseDate: String? = null,
)

data class MovieDto(
    val id: Int? = null,
    val name: String? = null,
    val posterPath: String? = null,
    val duration: Int? = null,
    val releaseDate: String? = null,
    val youtubeMovie: String? = null,
    val trailer: String? = null,
    val rate: Double? = null,
    val genres: List<GenreDto>? = null,
    val actors: List<MovieStaffDto>? = null,
    val directors: List<MovieStaffDto>? = null,
)

data class GenreDto(
    val name: String? = null,
)

data class MovieStaffDto(
    val id: Int? = null,
    val name: String? = null,
)

