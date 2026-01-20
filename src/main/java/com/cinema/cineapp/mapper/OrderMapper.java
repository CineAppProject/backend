package com.cinema.cineapp.mapper;


import com.cinema.cineapp.domain.model.Movie;
import com.cinema.cineapp.domain.model.Order;
import com.cinema.cineapp.domain.model.Ticket;
import com.cinema.cineapp.dto.request.order.CreateOrderRequest;
import com.cinema.cineapp.dto.response.order.CreateOrderResponse;
import com.cinema.cineapp.dto.response.order.MovieResponse;
import com.cinema.cineapp.dto.response.order.OrderResponse;
import com.cinema.cineapp.dto.response.order.TicketResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "user", ignore = true)
    Order fromCreateOrderRequestToOrder(CreateOrderRequest request);

    @Mapping(target = "status", constant = "CREATED")
    CreateOrderResponse fromOrderToCreateOrderResponse(Order order);

    MovieResponse fromMovieToMovieResponse(Movie movie);
    TicketResponse fromTicketToTicketResponse(Ticket ticket);
    List<TicketResponse> fromTicketsToTicketsResponse(List<Ticket> tickets);
    OrderResponse fromOrderToOrderResponse(Order order);
    List<OrderResponse> fromOrdersToOrdersResponse(List<Order> orders);
}
