package com.cinema.cineapp.dto.request.order;

import com.cinema.cineapp.dto.request.ticket.TicketRequest;

import java.util.List;

public class CreateOrderRequest {
    private Long userId;
    private String paymentMethod;
    private List<TicketRequest> ticketList;

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public Long getUserId() {
        return userId;
    }

    public List<TicketRequest> getTicketList() {
        return ticketList;
    }
}
