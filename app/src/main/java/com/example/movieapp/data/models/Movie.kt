package com.example.movieapp.data.models

data class Movie(
    val title: String,
    val year: String,
    val rating: Double,
    val posterUrl: String? = null,
    val id: Long,
    val overview: String? = null
)