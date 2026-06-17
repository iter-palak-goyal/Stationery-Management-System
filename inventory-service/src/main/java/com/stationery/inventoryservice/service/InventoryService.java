package com.stationery.inventoryservice.service;

import com.stationery.inventoryservice.dto.StationeryItemRequest;
import com.stationery.inventoryservice.dto.StationeryItemResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * Inventory Service interface.
 */
public interface InventoryService {

    StationeryItemResponse createItem(StationeryItemRequest request, String adminEmail);

    StationeryItemResponse getItemById(Long id);

    Page<StationeryItemResponse> getAllItems(Pageable pageable);

    Page<StationeryItemResponse> getItemsByCategory(String category, Pageable pageable);

    StationeryItemResponse updateItem(Long id, StationeryItemRequest request, String adminEmail);

    void deleteItem(Long id);

    List<StationeryItemResponse> getLowStockItems();

    boolean deductQuantity(Long itemId, Integer quantity);
}