package com.example.oraimunka.ui.movies

import android.content.Intent
import androidx.core.net.toUri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.CachePolicy
import coil.request.ImageRequest
import java.util.Locale

@Composable
fun MovieDetailsRoute(
    movieId: String,
    viewModel: MovieDetailsViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(movieId) {
        viewModel.loadMovie(movieId)
    }

    MovieDetailsScreen(
        uiState = uiState,
        onBack = onBack,
        modifier = modifier,
    )
}

@Composable
fun MovieDetailsScreen(
    uiState: MovieDetailsUiState,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .systemBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
    ) {
        OutlinedButton(onClick = onBack) {
            Text("Back")
        }

        when {
            uiState.isLoading -> {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 40.dp),
                    horizontalArrangement = Arrangement.Center,
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.errorMessage != null -> {
                Text(
                    text = uiState.errorMessage,
                    modifier = Modifier.padding(top = 16.dp),
                )
            }

            uiState.movie != null -> {
                val movie = uiState.movie
                val trailerUrl = when {
                    movie.trailerUrl.isNotBlank() -> movie.trailerUrl
                    movie.youtubeMovie.isNotBlank() -> movie.youtubeMovie
                    else -> ""
                }

                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(movie.posterPath)
                        // Wikimedia often blocks default okhttp UA, so use a browser-like one.
                        .setHeader("User-Agent", "Mozilla/5.0")
                        .setHeader("Referer", "https://en.wikipedia.org/")
                        .setHeader("Accept", "image/avif,image/webp,image/apng,image/*,*/*;q=0.8")
                        .diskCachePolicy(CachePolicy.ENABLED)
                        .build(),
                    contentDescription = movie.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                )

                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 16.dp),
                )

                if (trailerUrl.isNotBlank()) {
                    Button(
                        onClick = {
                            runCatching {
                                val intent = Intent(Intent.ACTION_VIEW, trailerUrl.toUri())
                                context.startActivity(intent)
                            }
                        },
                        modifier = Modifier.padding(top = 12.dp),
                    ) {
                        Text("Watch trailer")
                    }
                }

                Text(
                    "Potatoes: ${String.format(Locale.getDefault(), "%.1f", movie.rate)} / 5",
                    modifier = Modifier.padding(top = 12.dp),
                )
                Text("Duration: ${movie.durationMinutes} min", modifier = Modifier.padding(top = 8.dp))
                Text("Release date: ${movie.releaseDate}", modifier = Modifier.padding(top = 8.dp))
                Text("Genres: ${movie.genres.map { it.name }.joinToString()}", modifier = Modifier.padding(top = 8.dp))
                Text("Actors: ${movie.actors.map { it.name }.joinToString()}", modifier = Modifier.padding(top = 8.dp))
                Text("Directors: ${movie.directors.map { it.name }.joinToString()}", modifier = Modifier.padding(top = 8.dp))
            }

            else -> {
                Text(
                    text = "No details to display",
                    modifier = Modifier.padding(top = 16.dp),
                )
            }
        }
    }
}

