package com.cinema.cineapp.service;

import com.cinema.cineapp.dto.request.movie.CreateMovieRequest;
import com.cinema.cineapp.dto.request.movie.UpdateMovieRequest;
import com.cinema.cineapp.dto.response.movie.CreateMovieResponse;
import com.cinema.cineapp.dto.response.movie.MovieResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface MovieService {
    CreateMovieResponse createMovie(CreateMovieRequest request, MultipartFile image);
    List<MovieResponse> getAllMovies();
    MovieResponse updateMovie(Long movieId, UpdateMovieRequest request, MultipartFile image);
}
