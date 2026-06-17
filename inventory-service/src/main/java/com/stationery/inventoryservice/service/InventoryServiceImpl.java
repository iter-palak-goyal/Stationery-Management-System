package com.stationery.inventoryservice.service;

import com.stationery.inventoryservice.dto.StationeryItemRequest;
import com.stationery.inventoryservice.dto.StationeryItemResponse;
import com.stationery.inventoryservice.entity.Category;
import com.stationery.inventoryservice.entity.StationeryItem;
import com.stationery.inventoryservice.exception.ItemNotFoundException;
import com.stationery.inventoryservice.repository.StationeryItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Inventory Service Implementation.
 */
@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private StationeryItemRepository itemRepository;

    @Override
    public StationeryItemResponse createItem(StationeryItemRequest request,
                                              String adminEmail) {
        StationeryItem item = StationeryItem.builder()
                .name(request.getName())
                .category(Category.valueOf(request.getCategory().toUpperCase()))
                .unit(request.getUnit())
                .availableQuantity(request.getAvailableQuantity())
                .minimumQuantity(request.getMinimumQuantity())
                .updatedBy(adminEmail)
                .build();

        StationeryItem saved = itemRepository.save(item);
        return mapToResponse(saved);
    }

    @Override
    public StationeryItemResponse getItemById(Long id) {
        StationeryItem item = itemRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException(
                        "Item not found with id: " + id));
        return mapToResponse(item);
    }

    @Override
    public Page<StationeryItemResponse> getAllItems(Pageable pageable) {
        return itemRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Override
    public Page<StationeryItemResponse> getItemsByCategory(String category,
                                                            Pageable pageable) {
        Category cat = Category.valueOf(category.toUpperCase());
        return itemRepository.findByCategory(cat, pageable)
                .map(this::mapToResponse);
    }

    @Override
    public StationeryItemResponse updateItem(Long id,
                                              StationeryItemRequest request,
                                              String adminEmail) {
        StationeryItem item = itemRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException(
                        "Item not found with id: " + id));

        // Audit log — track what changed
        item.setName(request.getName());
        item.setCategory(Category.valueOf(request.getCategory().toUpperCase()));
        item.setUnit(request.getUnit());
        item.setAvailableQuantity(request.getAvailableQuantity());
        item.setMinimumQuantity(request.getMinimumQuantity());
        item.setUpdatedBy(adminEmail);

        StationeryItem updated = itemRepository.save(item);
        return mapToResponse(updated);
    }

    @Override
    public void deleteItem(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new ItemNotFoundException("Item not found with id: " + id);
        }
        itemRepository.deleteById(id);
    }

    @Override
    public List<StationeryItemResponse> getLowStockItems() {
        return itemRepository.findLowStockItems()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public boolean deductQuantity(Long itemId, Integer quantity) {
        StationeryItem item = itemRepository.findById(itemId)
                .orElseThrow(() -> new ItemNotFoundException(
                        "Item not found with id: " + itemId));

        if (item.getAvailableQuantity() < quantity) {
            return false;
        }

        item.setAvailableQuantity(item.getAvailableQuantity() - quantity);
        itemRepository.save(item);
        return true;
    }

    /**
     * Maps StationeryItem entity to response DTO.
     * Sets lowStock flag if available <= minimum.
     */
    private StationeryItemResponse mapToResponse(StationeryItem item) {
        boolean lowStock = item.getAvailableQuantity()
                <= item.getMinimumQuantity();

        return StationeryItemResponse.builder()
                .id(item.getId())
                .name(item.getName())
                .category(item.getCategory().name())
                .unit(item.getUnit())
                .availableQuantity(item.getAvailableQuantity())
                .minimumQuantity(item.getMinimumQuantity())
                .lowStock(lowStock)
                .createdAt(item.getCreatedAt())
                .updatedAt(item.getUpdatedAt())
                .updatedBy(item.getUpdatedBy())
                .build();
    }
}