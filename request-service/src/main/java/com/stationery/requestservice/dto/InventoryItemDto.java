package com.stationery.requestservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Mirrors the response shape of inventory-service's StationeryItemResponse.
 * Used to deserialize the Feign response when this service calls inventory-service.
 * @JsonIgnoreProperties guards against field mismatches breaking deserialization.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InventoryItemDto {

    private Long id;
    private String name;
    private String category;
    private String unit;
    private Integer availableQuantity;
    private Integer minimumQuantity;
    private boolean lowStock;

    public InventoryItemDto() {}

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getUnit() { return unit; }
    public Integer getAvailableQuantity() { return availableQuantity; }
    public Integer getMinimumQuantity() { return minimumQuantity; }
    public boolean isLowStock() { return lowStock; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setUnit(String unit) { this.unit = unit; }
    public void setAvailableQuantity(Integer availableQuantity) { this.availableQuantity = availableQuantity; }
    public void setMinimumQuantity(Integer minimumQuantity) { this.minimumQuantity = minimumQuantity; }
    public void setLowStock(boolean lowStock) { this.lowStock = lowStock; }
}