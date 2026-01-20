package com.cinema.cineapp.service;

import com.cinema.cineapp.dto.request.order.CreateOrderRequest;
import com.cinema.cineapp.dto.response.order.CreateOrderResponse;
import com.cinema.cineapp.dto.response.order.OrderResponse;
import jakarta.mail.MessagingException;

import java.util.List;

public interface OrderService {
    CreateOrderResponse createOrder(CreateOrderRequest request);
    List<OrderResponse> getOrdersByUser(Long userId);
}
