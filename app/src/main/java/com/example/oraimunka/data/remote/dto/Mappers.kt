package com.example.oraimunka.data.remote.dto

import com.example.oraimunka.data.model.Genre
import com.example.oraimunka.data.model.MovieDetails
import com.example.oraimunka.data.model.MovieSummary
import com.example.oraimunka.data.model.Person

private fun String?.asHttpsUrlOrEmpty(): String {
    val value = this?.trim().orEmpty()
    if (value.equals("not fetched", ignoreCase = true)) return ""

    return when {
        value.isBlank() -> ""
        value.startsWith("//") -> "https:$value"
        value.startsWith("http://") -> value.replaceFirst("http://", "https://")
        value.startsWith("https://") -> value
        value.startsWith("/") -> "https://notkulonme.hu$value"
        else -> "https://$value"
    }.replace(" ", "%20")
}

private fun String?.asYoutubeWatchUrlOrEmpty(): String {
    val value = this?.trim().orEmpty()
    return when {
        value.isBlank() -> ""
        value.startsWith("http://") || value.startsWith("https://") -> value
        else -> "https://www.youtube.com/watch?v=$value"
    }
}

fun SearchMovieDto.toModel(): MovieSummary {
    return MovieSummary(
        id = id.orEmpty(),
        title = name.orEmpty(),
        posterPath = posterPath.asHttpsUrlOrEmpty(),
        releaseDate = releaseDate.orEmpty(),
        genres = genres.orEmpty().map { Genre(name = it.name.orEmpty()) },
    )
}

fun MovieDto.toModel(): MovieDetails {
    return MovieDetails(
        id = id ?: 0,
        title = name.orEmpty(),
        posterPath = posterPath.asHttpsUrlOrEmpty(),
        durationMinutes = duration ?: 0,
        releaseDate = releaseDate.orEmpty(),
        trailerUrl = trailer.asYoutubeWatchUrlOrEmpty(),
        youtubeMovie = youtubeMovie.asYoutubeWatchUrlOrEmpty(),
        rate = rate ?: 0.0,
        genres = genres.orEmpty().map { Genre(name = it.name.orEmpty()) },
        actors = actors.orEmpty().map { Person(id = it.id ?: 0, name = it.name.orEmpty()) },
        directors = directors.orEmpty().map { Person(id = it.id ?: 0, name = it.name.orEmpty()) },
    )
}

