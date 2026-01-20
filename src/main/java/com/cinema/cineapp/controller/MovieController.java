package com.cinema.cineapp.controller;

import com.cinema.cineapp.dto.request.movie.CreateMovieRequest;
import com.cinema.cineapp.dto.request.movie.UpdateMovieRequest;
import com.cinema.cineapp.dto.request.user.UpdateUserStatusRequest;
import com.cinema.cineapp.dto.response.movie.CreateMovieResponse;
import com.cinema.cineapp.dto.response.movie.MovieResponse;
import com.cinema.cineapp.dto.response.user.UpdateUserStatusResponse;
import com.cinema.cineapp.dto.response.user.UserResponse;
import com.cinema.cineapp.service.MovieService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.hibernate.sql.Update;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Tag(name = "Movies", description = "Movie management")
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @Operation(summary = "Create a movie", description = "Creates a new movie with image")
    @ApiResponse(responseCode = "201", description = "Movie created")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    @PostMapping(value = "/movies", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CreateMovieResponse> createMovie(
            @Valid @RequestPart("movie") String movieJson,
            @RequestPart("image") MultipartFile image
    ) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        CreateMovieRequest request =
                objectMapper.readValue(movieJson, CreateMovieRequest.class);
        CreateMovieResponse response = movieService.createMovie(request, image);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get movies", description = "Get a complete list of movies")
    @ApiResponse(responseCode = "201", description = "Movies retrieved")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    @GetMapping("/movies")
    public ResponseEntity<List<MovieResponse>> getAllMovies(){
        List<MovieResponse> response = movieService.getAllMovies();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Update movie", description = "Update movie information")
    @ApiResponse(responseCode = "204", description = "User status updated")
    @ApiResponse(responseCode = "404", description = "User not found")
    @PatchMapping(value="/movies/{movieId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<MovieResponse> updateMovie(
            @PathVariable Long movieId,
            @Valid @RequestPart(value="movie", required = false) String movieJson,
            @RequestPart(value="image", required = false) MultipartFile image) throws JsonProcessingException {

        UpdateMovieRequest request;
        if (movieJson != null) {
            ObjectMapper objectMapper = new ObjectMapper();
            request = objectMapper.readValue(movieJson, UpdateMovieRequest.class);
        } else {
            request = new UpdateMovieRequest();
        }


        MovieResponse response = movieService.updateMovie(movieId, request, image);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


}
