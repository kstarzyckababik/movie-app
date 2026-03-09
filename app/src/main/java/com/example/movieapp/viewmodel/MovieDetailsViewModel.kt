package com.example.movieapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.models.Movie
import com.example.movieapp.data.models.MovieState
import com.example.movieapp.data.util.Resource

import com.example.myapplication.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.collections.find

class MovieDetailsViewModel : ViewModel(){
    private val repository = MovieRepository()

    private val _movie = MutableStateFlow(MovieState())
    val movie: StateFlow<MovieState> = _movie

    fun getMovieById(movieId: Long) {

        viewModelScope.launch {

            when(val result = repository.getMovies()) {

                is Resource.Success -> {

                    val movies = result.data as List<Movie>


                    _movie.value = MovieState(movie = movies.find { it.id == movieId })
                }

                is Resource.Error -> {
                    println(result.message)
                    _movie.value = (MovieState(errors = Error(result.message)))
                }

                is Resource.Loading -> {}
            }
        }

    }


}