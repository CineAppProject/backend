package com.cinema.cineapp.controller;

import com.cinema.cineapp.dto.request.movie.CreateMovieRequest;
import com.cinema.cineapp.dto.request.movie.UpdateMovieRequest;
import com.cinema.cineapp.dto.request.order.CreateOrderRequest;
import com.cinema.cineapp.dto.response.movie.CreateMovieResponse;
import com.cinema.cineapp.dto.response.movie.MovieResponse;
import com.cinema.cineapp.dto.response.order.CreateOrderResponse;
import com.cinema.cineapp.dto.response.order.OrderResponse;
import com.cinema.cineapp.service.MovieService;
import com.cinema.cineapp.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Orders", description = "Order management")
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @Operation(summary = "Create an order", description = "Creates a new order")
    @ApiResponse(responseCode = "201", description = "Order created")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    @PostMapping("/orders")
    public ResponseEntity<CreateOrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request){
        CreateOrderResponse response = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get orders", description = "Get orders from user")
    @ApiResponse(responseCode = "201", description = "Order created")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    @GetMapping("/orders/{userId}")
    public ResponseEntity<List<OrderResponse>> getOrdersByUser(@PathVariable Long userId){
        List<OrderResponse> response = orderService.getOrdersByUser(userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


}
