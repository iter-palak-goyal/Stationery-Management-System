package com.stationery.requestservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * Submitted by a student to request a stationery item.
 */
public class RequestCreateRequest {

    @NotNull(message = "Item ID is required")
    private Long itemId;

    @Min(value = 1, message = "Quantity must be at least 1")
    @NotNull(message = "Quantity is required")
    private Integer quantity;

    private String reason;

    public RequestCreateRequest() {}

    public RequestCreateRequest(Long itemId, Integer quantity, String reason) {
        this.itemId = itemId;
        this.quantity = quantity;
        this.reason = reason;
    }

    public Long getItemId() { return itemId; }
    public Integer getQuantity() { return quantity; }
    public String getReason() { return reason; }

    public void setItemId(Long itemId) { this.itemId = itemId; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public void setReason(String reason) { this.reason = reason; }
}