package com.stationery.requestservice.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Submitted by an admin to approve or reject a request.
 * status must be "APPROVED" or "REJECTED".
 */
public class RequestStatusUpdateRequest {

    @NotBlank(message = "Status is required")
    private String status;

    private String adminRemarks;

    public RequestStatusUpdateRequest() {}

    public RequestStatusUpdateRequest(String status, String adminRemarks) {
        this.status = status;
        this.adminRemarks = adminRemarks;
    }

    public String getStatus() { return status; }
    public String getAdminRemarks() { return adminRemarks; }

    public void setStatus(String status) { this.status = status; }
    public void setAdminRemarks(String adminRemarks) { this.adminRemarks = adminRemarks; }
}