package com.cinema.cineapp.mapper;

import com.cinema.cineapp.domain.model.Movie;
import com.cinema.cineapp.dto.request.movie.CreateMovieRequest;
import com.cinema.cineapp.dto.request.movie.UpdateMovieRequest;
import com.cinema.cineapp.dto.response.movie.CreateMovieResponse;
import com.cinema.cineapp.dto.response.movie.MovieResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MovieMapper {
    @Mapping(target = "isEnable", constant = "true")
    Movie fromCreateMovieRequestToMovie(CreateMovieRequest request);

    CreateMovieResponse fromMovieToCreateMovieResponse(Movie movie);

    List<MovieResponse> fromMoviesToListMovieResponse(List<Movie> movies);

    MovieResponse fromMovieToMovieResponse(Movie movie);
}
