package com.example.myapplication.data.repository

import com.example.movieapp.data.models.Movie
import com.example.movieapp.data.remote.RetrofitInstance
import com.example.movieapp.data.util.Resource
import javax.inject.Inject


class MovieRepository  {

    private val api = RetrofitInstance.api
    private val API_KEY = "c66d2b0f96903b0907e9ab3497f6b99d"



    suspend fun getMovies(): Resource<List<Movie>> {

        return try {

            val response = api.getPopularMovies(API_KEY)

            val movies = response.results.map {
                Movie(
                    title = it.title,
                    year = it.release_date,
                    rating = it.vote_average,
                    posterUrl = it.posterUrl,
                    id = it.id,
                    overview = it.overview
                )
            }

            Resource.Success(movies)

        } catch (e: Exception) {

            Resource.Error(e.message ?: "Unknown error")
        }
    }
}