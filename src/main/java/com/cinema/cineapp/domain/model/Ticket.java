package com.cinema.cineapp.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tickets")
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticketId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Long getTicketId() {
        return ticketId;
    }

    public Order getOrder() {
        return order;
    }

    public Movie getMovie() {
        return movie;
    }
}
