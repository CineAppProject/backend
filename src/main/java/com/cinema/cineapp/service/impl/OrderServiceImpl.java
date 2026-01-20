package com.cinema.cineapp.service.impl;

import com.cinema.cineapp.domain.model.Movie;
import com.cinema.cineapp.domain.model.Order;
import com.cinema.cineapp.domain.model.Ticket;
import com.cinema.cineapp.domain.model.User;
import com.cinema.cineapp.dto.request.order.CreateOrderRequest;
import com.cinema.cineapp.dto.request.ticket.TicketRequest;
import com.cinema.cineapp.dto.response.order.CreateOrderResponse;
import com.cinema.cineapp.dto.response.order.OrderResponse;
import com.cinema.cineapp.exception.ResourceNotFoundException;
import com.cinema.cineapp.mapper.OrderMapper;
import com.cinema.cineapp.repository.MovieRepository;
import com.cinema.cineapp.repository.OrderRepository;
import com.cinema.cineapp.repository.TicketRepository;
import com.cinema.cineapp.repository.UserRepository;
import com.cinema.cineapp.service.EmailService;
import com.cinema.cineapp.service.OrderService;
import jakarta.mail.MessagingException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderMapper orderMapper;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;
    private final MovieRepository movieRepository;
    private final EmailService emailService;

    public OrderServiceImpl(OrderMapper orderMapper, OrderRepository orderRepository, UserRepository userRepository, TicketRepository ticketRepository, MovieRepository movieRepository, EmailService emailService) {
        this.orderMapper = orderMapper;
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.ticketRepository = ticketRepository;
        this.movieRepository = movieRepository;
        this.emailService = emailService;
    }

    @Override
    public CreateOrderResponse createOrder(CreateOrderRequest request)  {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Order order = orderMapper.fromCreateOrderRequestToOrder(request);
        order.setUser(user);
        orderRepository.save(order);

        List<Movie> relatedMovies = new ArrayList<>();
        // Tickets creation
        for(TicketRequest ticketRequest: request.getTicketList() ){
            Ticket ticket = new Ticket();
            Movie relatedMovie = movieRepository.findById(ticketRequest.getMovieId())
                    .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));
            ticket.setOrder(order);
            ticket.setMovie(relatedMovie);
            ticketRepository.save(ticket);

            relatedMovies.add(relatedMovie);
        }
        // Email
        emailService.sendOrderConfirmation(user, order, relatedMovies );
        return orderMapper.fromOrderToCreateOrderResponse(order);

    }

    @Override
    public List<OrderResponse> getOrdersByUser(Long userId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        List<Order> orders = orderRepository.findOrdersWithTicketsAndMoviesByUserId(userId);
        return orderMapper.fromOrdersToOrdersResponse(orders);
    }
}
