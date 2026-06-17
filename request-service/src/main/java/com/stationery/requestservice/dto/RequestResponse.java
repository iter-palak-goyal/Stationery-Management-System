package com.stationery.requestservice.dto;

import java.time.LocalDateTime;

public class RequestResponse {

    private Long id;
    private Long studentId;
    private Long itemId;
    private String itemName;
    private Integer quantity;
    private String status;
    private String reason;
    private String adminRemarks;
    private LocalDateTime requestedAt;
    private LocalDateTime processedAt;
    private String processedBy;

    public RequestResponse() {}

    public RequestResponse(Long id, Long studentId, Long itemId, String itemName,
                            Integer quantity, String status, String reason,
                            String adminRemarks, LocalDateTime requestedAt,
                            LocalDateTime processedAt, String processedBy) {
        this.id = id;
        this.studentId = studentId;
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.status = status;
        this.reason = reason;
        this.adminRemarks = adminRemarks;
        this.requestedAt = requestedAt;
        this.processedAt = processedAt;
        this.processedBy = processedBy;
    }

    // Getters
    public Long getId() { return id; }
    public Long getStudentId() { return studentId; }
    public Long getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public Integer getQuantity() { return quantity; }
    public String getStatus() { return status; }
    public String getReason() { return reason; }
    public String getAdminRemarks() { return adminRemarks; }
    public LocalDateTime getRequestedAt() { return requestedAt; }
    public LocalDateTime getProcessedAt() { return processedAt; }
    public String getProcessedBy() { return processedBy; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public void setItemId(Long itemId) { this.itemId = itemId; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public void setStatus(String status) { this.status = status; }
    public void setReason(String reason) { this.reason = reason; }
    public void setAdminRemarks(String adminRemarks) { this.adminRemarks = adminRemarks; }
    public void setRequestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; }
    public void setProcessedAt(LocalDateTime processedAt) { this.processedAt = processedAt; }
    public void setProcessedBy(String processedBy) { this.processedBy = processedBy; }

    // Builder
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Long studentId;
        private Long itemId;
        private String itemName;
        private Integer quantity;
        private String status;
        private String reason;
        private String adminRemarks;
        private LocalDateTime requestedAt;
        private LocalDateTime processedAt;
        private String processedBy;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder studentId(Long studentId) { this.studentId = studentId; return this; }
        public Builder itemId(Long itemId) { this.itemId = itemId; return this; }
        public Builder itemName(String itemName) { this.itemName = itemName; return this; }
        public Builder quantity(Integer quantity) { this.quantity = quantity; return this; }
        public Builder status(String status) { this.status = status; return this; }
        public Builder reason(String reason) { this.reason = reason; return this; }
        public Builder adminRemarks(String adminRemarks) { this.adminRemarks = adminRemarks; return this; }
        public Builder requestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; return this; }
        public Builder processedAt(LocalDateTime processedAt) { this.processedAt = processedAt; return this; }
        public Builder processedBy(String processedBy) { this.processedBy = processedBy; return this; }

        public RequestResponse build() {
            return new RequestResponse(id, studentId, itemId, itemName, quantity,
                    status, reason, adminRemarks, requestedAt, processedAt, processedBy);
        }
    }
}