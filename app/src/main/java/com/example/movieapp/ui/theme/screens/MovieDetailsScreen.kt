package com.example.movieapp.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.movieapp.viewmodel.MovieDetailsViewModel

@Composable
fun MovieDetailsScreen(
    viewModel: MovieDetailsViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    movieId: Long
) {


    val movieState by viewModel.movie.collectAsState()
    viewModel.getMovieById(movieId)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                if (movieState.errors != null) {
                    Text(text = movieState.errors!!.message ?: "Unknown error")
                }

                if (movieState.movie != null) {
                    val movie = movieState.movie!!
                    if (movie.posterUrl != null) {
                        AsyncImage(
                            model = movie.posterUrl,
                            contentDescription = "${movie.title} poster",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp)
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp)
                                .background(Color.Gray),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Brak plakatu", color = Color.White)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text("Tytuł: ${movie.title}", style = MaterialTheme.typography.headlineSmall)
                    Text("Rok:${movie.year}", style = MaterialTheme.typography.bodyMedium)
                    Text("Ocena: ${movie.rating}", style = MaterialTheme.typography.bodyMedium)



                    if (!movie.overview.isNullOrEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Opis: ${movie.overview}", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}