package com.cinema.cineapp.service.impl;

import com.cinema.cineapp.domain.model.Movie;
import com.cinema.cineapp.domain.model.User;
import com.cinema.cineapp.dto.request.movie.CreateMovieRequest;
import com.cinema.cineapp.dto.request.movie.UpdateMovieRequest;
import com.cinema.cineapp.dto.response.movie.CreateMovieResponse;
import com.cinema.cineapp.dto.response.movie.MovieResponse;
import com.cinema.cineapp.exception.ResourceNotFoundException;
import com.cinema.cineapp.mapper.MovieMapper;
import com.cinema.cineapp.repository.MovieRepository;
import com.cinema.cineapp.service.MovieService;
import com.cinema.cineapp.service.S3StorageService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {

    private final MovieMapper movieMapper;
    private final MovieRepository movieRepository;
    private final S3StorageService s3StorageService;

    public MovieServiceImpl(MovieMapper movieMapper, MovieRepository movieRepository, S3StorageService s3StorageService) {
        this.movieMapper = movieMapper;
        this.movieRepository = movieRepository;
        this.s3StorageService = s3StorageService;
    }

    @Override
    public CreateMovieResponse createMovie(CreateMovieRequest request, MultipartFile image) {
        String imageUrl = s3StorageService.uploadImage(image);
        request.setImage(imageUrl);
        Movie movie = movieMapper.fromCreateMovieRequestToMovie(request);
        Movie savedMovie = movieRepository.save(movie);
        return movieMapper.fromMovieToCreateMovieResponse(savedMovie);
    }


    @Override
    public List<MovieResponse> getAllMovies(){
        List<Movie> movies = movieRepository.findAll();
        return movieMapper.fromMoviesToListMovieResponse(movies);
    }

    @Override
    @Transactional
    public MovieResponse updateMovie(Long movieId, UpdateMovieRequest updateMovieRequest, MultipartFile image){
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found: " + movieId));

        if (image != null) {
            String imageUrl = s3StorageService.uploadImage(image);
            movie.setImage(imageUrl);
        }
        if (updateMovieRequest.getTitle() != null) {
            movie.setTitle(updateMovieRequest.getTitle());
        }
        if (updateMovieRequest.getDescription() != null) {
            movie.setDescription(updateMovieRequest.getDescription());
        }
        if (updateMovieRequest.getIsEnable() != null) {
            movie.setIsEnable(updateMovieRequest.getIsEnable());
        }

        return movieMapper.fromMovieToMovieResponse(movie);
    }


}
