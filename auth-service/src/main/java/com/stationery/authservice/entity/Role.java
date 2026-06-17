package com.stationery.authservice.entity;

/**
 * Two roles in the system:
 * ADMIN - can manage inventory and approve/reject requests
 * STUDENT - can browse inventory and submit requests
 */
public enum Role {
    ADMIN,
    STUDENT
}