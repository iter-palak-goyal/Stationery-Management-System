package com.stationery.requestservice.entity;

/**
 * Lifecycle of a stationery request.
 * PENDING   - submitted by student, awaiting admin decision
 * APPROVED  - admin approved, stock was deducted in inventory-service
 * REJECTED  - admin rejected, no stock impact
 */
public enum RequestStatus {
    PENDING,
    APPROVED,
    REJECTED
}