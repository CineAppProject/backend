package com.cinema.cineapp.dto.response.movie;

public class MovieResponse {
    private Long movieId;
    private String title;
    private String description;
    private String image;
    private Boolean isEnable;

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setIsEnable(Boolean isEnable){
        this.isEnable = isEnable;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getImage() {
        return image;
    }

    public Boolean getIsEnable(){
        return isEnable;
    }

    public Long getMovieId() {
        return movieId;
    }


}
