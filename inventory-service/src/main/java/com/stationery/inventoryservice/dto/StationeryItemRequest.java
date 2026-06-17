package com.stationery.inventoryservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request DTO for creating or updating a stationery item.
 */
public class StationeryItemRequest {

    @NotBlank(message = "Item name is required")
    private String name;

    @NotNull(message = "Category is required")
    private String category;

    @NotBlank(message = "Unit is required")
    private String unit;

    @Min(value = 0, message = "Available quantity cannot be negative")
    @NotNull(message = "Available quantity is required")
    private Integer availableQuantity;

    @Min(value = 0, message = "Minimum quantity cannot be negative")
    @NotNull(message = "Minimum quantity is required")
    private Integer minimumQuantity;

    public StationeryItemRequest() {}

    public StationeryItemRequest(String name, String category, String unit,
                                  Integer availableQuantity, Integer minimumQuantity) {
        this.name = name;
        this.category = category;
        this.unit = unit;
        this.availableQuantity = availableQuantity;
        this.minimumQuantity = minimumQuantity;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getUnit() { return unit; }
    public Integer getAvailableQuantity() { return availableQuantity; }
    public Integer getMinimumQuantity() { return minimumQuantity; }

    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setUnit(String unit) { this.unit = unit; }
    public void setAvailableQuantity(Integer availableQuantity) { this.availableQuantity = availableQuantity; }
    public void setMinimumQuantity(Integer minimumQuantity) { this.minimumQuantity = minimumQuantity; }
}