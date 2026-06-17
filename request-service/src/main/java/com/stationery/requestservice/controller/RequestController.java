package com.stationery.requestservice.controller;

import com.stationery.requestservice.dto.RequestCreateRequest;
import com.stationery.requestservice.dto.RequestResponse;
import com.stationery.requestservice.dto.RequestStatusUpdateRequest;
import com.stationery.requestservice.service.RequestService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Request Controller.
 * Base path: /api/requests
 * Role checks mirror inventory-service: gateway forwards X-User-Id / X-User-Role,
 * this service trusts those headers since the gateway already validated the JWT.
 */
@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "*")
public class RequestController {

    @Autowired
    private RequestService requestService;

    /**
     * Student submits a new request.
     * POST /api/requests
     */
    @PostMapping
    public ResponseEntity<RequestResponse> createRequest(
            @Valid @RequestBody RequestCreateRequest request,
            @RequestHeader(value = "X-User-Role", defaultValue = "") String role,
            @RequestHeader(value = "X-User-Id", defaultValue = "") String userId) {

        if (!"STUDENT".equals(role)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        RequestResponse response =
                requestService.createRequest(request, Long.valueOf(userId));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Student views their own request history.
     * GET /api/requests/my?page=0&size=20
     */
    @GetMapping("/my")
    public ResponseEntity<Page<RequestResponse>> getMyRequests(
            @RequestHeader(value = "X-User-Id", defaultValue = "") String userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(
                requestService.getRequestsByStudent(Long.valueOf(userId), pageable));
    }

    /**
     * Admin views all requests, optionally filtered by status.
     * GET /api/requests?status=PENDING&page=0&size=20
     */
    @GetMapping
    public ResponseEntity<Page<RequestResponse>> getAllRequests(
            @RequestHeader(value = "X-User-Role", defaultValue = "") String role,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        if (!"ADMIN".equals(role)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        Pageable pageable = PageRequest.of(page, size);

        if (status != null && !status.isBlank()) {
            return ResponseEntity.ok(requestService.getRequestsByStatus(status, pageable));
        }
        return ResponseEntity.ok(requestService.getAllRequests(pageable));
    }

    /**
     * Get a single request by ID.
     * GET /api/requests/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<RequestResponse> getRequestById(@PathVariable Long id) {
        return ResponseEntity.ok(requestService.getRequestById(id));
    }

    /**
     * Admin approves or rejects a request.
     * PUT /api/requests/{id}/status
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<RequestResponse> updateRequestStatus(
            @PathVariable Long id,
            @Valid @RequestBody RequestStatusUpdateRequest update,
            @RequestHeader(value = "X-User-Role", defaultValue = "") String role,
            @RequestHeader(value = "X-User-Id", defaultValue = "") String userId) {

        if (!"ADMIN".equals(role)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        return ResponseEntity.ok(
                requestService.updateRequestStatus(id, update, userId));
    }
}