package com.example.movieapp.viewmodel

import androidx.lifecycle.ViewModel

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.models.Movie
import com.example.movieapp.data.util.Resource

import com.example.myapplication.data.repository.MovieRepository
import kotlinx.coroutines.launch
import javax.inject.Inject

class MovieListViewModel : ViewModel(){

    private val repository = MovieRepository()


    private val _movies = MutableStateFlow<List<Movie>>(emptyList())

    val movies: StateFlow<List<Movie>> = _movies

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        fetchMovies()

    }

    private fun fetchMovies() {

        viewModelScope.launch {

            when(val result = repository.getMovies()) {

                is Resource.Success -> {
                    _movies.value = result.data
                }

                is Resource.Error -> {
                    println(result.message)
                }

                is Resource.Loading -> {}
            }
        }
    }

    fun addMovie(movie: Movie) {
        _movies.value = _movies.value + movie
    }
}