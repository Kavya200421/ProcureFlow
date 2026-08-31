package com.procureflow.dto;

public class OrderSummaryResponseDto {

    private Long orderId;
    private String summary;

    public OrderSummaryResponseDto() {
    }

    public OrderSummaryResponseDto(Long orderId, String summary) {
        this.orderId = orderId;
        this.summary = summary;
    }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
}
