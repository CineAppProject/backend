package com.cinema.cineapp.dto.response.order;

public class MovieResponse {
    private Long movieId;
    private String description;
    private String image;
    private String title;

    public Long getMovieId() {
        return movieId;
    }

    public String getDescription() {
        return description;
    }

    public String getImage() {
        return image;
    }

    public String getTitle() {
        return title;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

