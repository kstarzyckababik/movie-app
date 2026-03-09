# 🎬 MovieApp

Simple Android application that displays popular movies using The Movie Database (TMDB) API.

The app allows users to browse a list of movies and view details including poster, release year and rating.

## Features

- Fetch movies from TMDB API
- Display movies in a scrollable list
- Movie details screen with poster and information
- Modern UI built with Jetpack Compose
- Navigation between screens
- State management using ViewModel and StateFlow

## Tech Stack

- Kotlin
- Jetpack Compose
- MVVM architecture
- Retrofit
- StateFlow
- Navigation Compose
- Coil (image loading)

## Screenshots

| Movies List                        | Movie Details                       |
|------------------------------------|-------------------------------------|
| ![Movies](screenshots/screen1.jpg) | ![Details](screenshots/screen2.jpg) |


## Architecture

The project follows a simple MVVM structure:

DATA
- remote
- repository
- util
- models

UI
- screens
- components

VIEWMODEL

NAVIGATION



## API

Movie data is provided by:

The Movie Database (TMDB) API  
https://www.themoviedb.org/

## Future Improvements

- Dependency Injection (Hilt)  - in progress 
- Error handling improvements
- Pagination
- UI enhancements
- Search functionality
