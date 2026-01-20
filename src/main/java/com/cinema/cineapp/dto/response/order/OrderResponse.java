package com.cinema.cineapp.dto.response.order;

import java.util.List;

public class OrderResponse {
    private Long orderId;
    private String paymentMethod;
    private List<TicketResponse> tickets;

    public Long getOrderId() {
        return orderId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }


    public List<TicketResponse> getTickets() {
        return tickets;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setTickets(List<TicketResponse> tickets) {
        this.tickets = tickets;
    }
}

