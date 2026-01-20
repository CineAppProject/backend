package com.cinema.cineapp.dto.response.order;

public class TicketResponse {
    private Long ticketId;
    private MovieResponse movie;

    public Long getTicketId() {
        return ticketId;
    }

    public MovieResponse getMovie() {
        return movie;
    }

    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }

    public void setMovie(MovieResponse movie) {
        this.movie = movie;
    }
}

