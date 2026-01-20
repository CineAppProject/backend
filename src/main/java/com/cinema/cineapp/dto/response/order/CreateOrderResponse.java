package com.cinema.cineapp.dto.response.order;

public class CreateOrderResponse {
    private Long orderId;
    private String status;

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getStatus() {
        return status;
    }
}
