package com.procureflow.dto;

import com.procureflow.entity.OrderStatus;
import jakarta.validation.constraints.NotNull;

// A tiny DTO used only by PUT /api/orders/{id}/status
// so the client can send just { "status": "APPROVED" } instead of the whole order.
public class OrderStatusUpdateDto {

    @NotNull(message = "status is required")
    private OrderStatus status;

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}
