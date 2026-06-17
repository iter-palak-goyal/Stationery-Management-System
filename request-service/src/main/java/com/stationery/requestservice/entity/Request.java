package com.stationery.requestservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * Request entity — stored in request_db.
 * Represents a student's request for a stationery item.
 */
@Entity
@Table(name = "requests")
public class Request {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Student ID is required")
    @Column(name = "student_id", nullable = false)
    private Long studentId;

    @NotNull(message = "Item ID is required")
    @Column(name = "item_id", nullable = false)
    private Long itemId;

    @Column(name = "item_name")
    private String itemName;

    @Min(value = 1, message = "Quantity must be at least 1")
    @Column(nullable = false)
    private Integer quantity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestStatus status;

    @Column(length = 500)
    private String reason;

    @Column(name = "admin_remarks", length = 500)
    private String adminRemarks;

    @Column(name = "requested_at", nullable = false, updatable = false)
    private LocalDateTime requestedAt;

    @Column(name = "processed_at")
    private LocalDateTime processedAt;

    @Column(name = "processed_by")
    private String processedBy;

    public Request() {}

    @PrePersist
    protected void onCreate() {
        requestedAt = LocalDateTime.now();
        if (status == null) {
            status = RequestStatus.PENDING;
        }
    }

    // Getters
    public Long getId() { return id; }
    public Long getStudentId() { return studentId; }
    public Long getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public Integer getQuantity() { return quantity; }
    public RequestStatus getStatus() { return status; }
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
    public void setStatus(RequestStatus status) { this.status = status; }
    public void setReason(String reason) { this.reason = reason; }
    public void setAdminRemarks(String adminRemarks) { this.adminRemarks = adminRemarks; }
    public void setRequestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; }
    public void setProcessedAt(LocalDateTime processedAt) { this.processedAt = processedAt; }
    public void setProcessedBy(String processedBy) { this.processedBy = processedBy; }

    // Builder
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long studentId;
        private Long itemId;
        private String itemName;
        private Integer quantity;
        private RequestStatus status;
        private String reason;

        public Builder studentId(Long studentId) { this.studentId = studentId; return this; }
        public Builder itemId(Long itemId) { this.itemId = itemId; return this; }
        public Builder itemName(String itemName) { this.itemName = itemName; return this; }
        public Builder quantity(Integer quantity) { this.quantity = quantity; return this; }
        public Builder status(RequestStatus status) { this.status = status; return this; }
        public Builder reason(String reason) { this.reason = reason; return this; }

        public Request build() {
            Request r = new Request();
            r.studentId = this.studentId;
            r.itemId = this.itemId;
            r.itemName = this.itemName;
            r.quantity = this.quantity;
            r.status = this.status == null ? RequestStatus.PENDING : this.status;
            r.reason = this.reason;
            return r;
        }
    }
}