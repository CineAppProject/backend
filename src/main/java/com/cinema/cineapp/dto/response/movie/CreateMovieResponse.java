package com.cinema.cineapp.dto.response.movie;

public class CreateMovieResponse {
    private Long movieId;
    private String title;

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getMovieId() {
        return movieId;
    }

    public String getTitle() {
        return title;
    }
}
