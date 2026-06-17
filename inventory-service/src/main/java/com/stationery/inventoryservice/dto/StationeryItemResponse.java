package com.stationery.inventoryservice.dto;

import java.time.LocalDateTime;

/**
 * Response DTO for stationery item.
 * Includes low stock indicator.
 */
public class StationeryItemResponse {

    private Long id;
    private String name;
    private String category;
    private String unit;
    private Integer availableQuantity;
    private Integer minimumQuantity;
    private boolean lowStock;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String updatedBy;

    public StationeryItemResponse() {}

    public StationeryItemResponse(Long id, String name, String category,
                                   String unit, Integer availableQuantity,
                                   Integer minimumQuantity, boolean lowStock,
                                   LocalDateTime createdAt, LocalDateTime updatedAt,
                                   String updatedBy) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.unit = unit;
        this.availableQuantity = availableQuantity;
        this.minimumQuantity = minimumQuantity;
        this.lowStock = lowStock;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.updatedBy = updatedBy;
    }

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getUnit() { return unit; }
    public Integer getAvailableQuantity() { return availableQuantity; }
    public Integer getMinimumQuantity() { return minimumQuantity; }
    public boolean isLowStock() { return lowStock; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public String getUpdatedBy() { return updatedBy; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setUnit(String unit) { this.unit = unit; }
    public void setAvailableQuantity(Integer availableQuantity) { this.availableQuantity = availableQuantity; }
    public void setMinimumQuantity(Integer minimumQuantity) { this.minimumQuantity = minimumQuantity; }
    public void setLowStock(boolean lowStock) { this.lowStock = lowStock; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }

    // Builder
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String name;
        private String category;
        private String unit;
        private Integer availableQuantity;
        private Integer minimumQuantity;
        private boolean lowStock;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String updatedBy;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder category(String category) { this.category = category; return this; }
        public Builder unit(String unit) { this.unit = unit; return this; }
        public Builder availableQuantity(Integer q) { this.availableQuantity = q; return this; }
        public Builder minimumQuantity(Integer q) { this.minimumQuantity = q; return this; }
        public Builder lowStock(boolean lowStock) { this.lowStock = lowStock; return this; }
        public Builder createdAt(LocalDateTime t) { this.createdAt = t; return this; }
        public Builder updatedAt(LocalDateTime t) { this.updatedAt = t; return this; }
        public Builder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }

        public StationeryItemResponse build() {
            return new StationeryItemResponse(id, name, category, unit,
                    availableQuantity, minimumQuantity, lowStock,
                    createdAt, updatedAt, updatedBy);
        }
    }
}