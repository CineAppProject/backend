package com.cinema.cineapp.service;

import com.cinema.cineapp.domain.model.Movie;
import com.cinema.cineapp.domain.model.Order;
import com.cinema.cineapp.domain.model.User;
import com.cinema.cineapp.dto.request.order.CreateOrderRequest;
import jakarta.mail.MessagingException;

import java.util.List;

public interface EmailService {
    public void sendOrderConfirmation(User user, Order order, List<Movie> relatedMovies);
}
