package com.stationery.inventoryservice.controller;

import com.stationery.inventoryservice.dto.StationeryItemRequest;
import com.stationery.inventoryservice.dto.StationeryItemResponse;
import com.stationery.inventoryservice.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Inventory Controller.
 * Base path: /api/inventory
 * Admin role required for create, update, delete.
 * Student role can view items.
 */
@RestController
@RequestMapping("/api/inventory")
@CrossOrigin(origins = "*")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    /**
     * Create a new stationery item — ADMIN only.
     * POST /api/inventory/items
     */
    @PostMapping("/items")
    public ResponseEntity<StationeryItemResponse> createItem(
            @Valid @RequestBody StationeryItemRequest request,
            @RequestHeader(value = "X-User-Role", defaultValue = "") String role,
            @RequestHeader(value = "X-User-Id", defaultValue = "") String userId) {

        if (!"ADMIN".equals(role)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        StationeryItemResponse response =
                inventoryService.createItem(request, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get all items with pagination — ADMIN and STUDENT.
     * GET /api/inventory/items?page=0&size=20&sort=name
     */
    @GetMapping("/items")
    public ResponseEntity<Page<StationeryItemResponse>> getAllItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "name") String sort) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sort));
        return ResponseEntity.ok(inventoryService.getAllItems(pageable));
    }

    /**
     * Get item by ID.
     * GET /api/inventory/items/{id}
     */
    @GetMapping("/items/{id}")
    public ResponseEntity<StationeryItemResponse> getItemById(
            @PathVariable Long id) {
        return ResponseEntity.ok(inventoryService.getItemById(id));
    }

    /**
     * Get items by category with pagination.
     * GET /api/inventory/items/category/{category}
     */
    @GetMapping("/items/category/{category}")
    public ResponseEntity<Page<StationeryItemResponse>> getItemsByCategory(
            @PathVariable String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(
                inventoryService.getItemsByCategory(category, pageable));
    }

    /**
     * Update a stationery item — ADMIN only.
     * PUT /api/inventory/items/{id}
     */
    @PutMapping("/items/{id}")
    public ResponseEntity<StationeryItemResponse> updateItem(
            @PathVariable Long id,
            @Valid @RequestBody StationeryItemRequest request,
            @RequestHeader(value = "X-User-Role", defaultValue = "") String role,
            @RequestHeader(value = "X-User-Id", defaultValue = "") String userId) {

        if (!"ADMIN".equals(role)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        return ResponseEntity.ok(
                inventoryService.updateItem(id, request, userId));
    }

    /**
     * Delete a stationery item — ADMIN only.
     * DELETE /api/inventory/items/{id}
     */
    @DeleteMapping("/items/{id}")
    public ResponseEntity<Void> deleteItem(
            @PathVariable Long id,
            @RequestHeader(value = "X-User-Role", defaultValue = "") String role) {

        if (!"ADMIN".equals(role)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        inventoryService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get low stock items — ADMIN only.
     * GET /api/inventory/items/low-stock
     */
    @GetMapping("/items/low-stock")
    public ResponseEntity<List<StationeryItemResponse>> getLowStockItems(
            @RequestHeader(value = "X-User-Role", defaultValue = "") String role) {

        if (!"ADMIN".equals(role)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        return ResponseEntity.ok(inventoryService.getLowStockItems());
    }

    /**
     * Deduct quantity — called internally by request-service via Feign.
     * PUT /api/inventory/items/{id}/deduct?quantity=5
     */
    @PutMapping("/items/{id}/deduct")
    public ResponseEntity<Boolean> deductQuantity(
            @PathVariable Long id,
            @RequestParam Integer quantity) {
        boolean success = inventoryService.deductQuantity(id, quantity);
        return ResponseEntity.ok(success);
    }
}