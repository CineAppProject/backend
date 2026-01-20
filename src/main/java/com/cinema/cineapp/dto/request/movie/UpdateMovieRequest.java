package com.cinema.cineapp.dto.request.movie;

public class UpdateMovieRequest {
    private String description;
    private String image;
    private Boolean isEnable;
    private String title;

    public String getDescription() {
        return description;
    }

    public String getImage() {
        return image;
    }

    public Boolean getIsEnable() {
        return isEnable;
    }

    public String getTitle() {
        return title;
    }
}
