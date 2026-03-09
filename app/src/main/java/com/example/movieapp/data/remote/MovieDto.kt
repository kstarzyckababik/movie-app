package com.example.movieapp.data.remote

data class MovieDto(
    val title: String,
    val release_date: String,
    val vote_average: Double,
    val poster_path: String? = null,
    val id: Long,
    val overview: String? = null
) {
    val posterUrl: String?
        get() = poster_path?.let { "https://image.tmdb.org/t/p/w500$it" }
}