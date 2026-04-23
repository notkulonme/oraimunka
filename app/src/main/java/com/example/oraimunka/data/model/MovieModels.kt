package com.example.oraimunka.data.model

data class Genre(
    val name: String,
)

data class Person(
    val id: Int,
    val name: String,
)

data class MovieSummary(
    val id: String,
    val title: String,
    val posterPath: String,
    val releaseDate: String,
    val genres: List<Genre>,
)

data class MovieDetails(
    val id: Int,
    val title: String,
    val posterPath: String,
    val durationMinutes: Int,
    val releaseDate: String,
    val trailerUrl: String,
    val youtubeMovie: String,
    val rate: Double,
    val genres: List<Genre>,
    val actors: List<Person>,
    val directors: List<Person>,
)

