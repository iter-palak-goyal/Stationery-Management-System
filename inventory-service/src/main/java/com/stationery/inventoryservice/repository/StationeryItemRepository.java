package com.stationery.inventoryservice.repository;

import com.stationery.inventoryservice.entity.Category;
import com.stationery.inventoryservice.entity.StationeryItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for StationeryItem.
 * Supports pagination (20 items per page as per requirements).
 */
@Repository
public interface StationeryItemRepository extends JpaRepository<StationeryItem, Long> {

    // Find by category
    Page<StationeryItem> findByCategory(Category category, Pageable pageable);

    // Find all with pagination
    Page<StationeryItem> findAll(Pageable pageable);

    // Find items where available quantity is below minimum (low stock)
    @Query("SELECT s FROM StationeryItem s WHERE s.availableQuantity <= s.minimumQuantity")
    List<StationeryItem> findLowStockItems();

    // Search by name containing keyword
    Page<StationeryItem> findByNameContainingIgnoreCase(String name, Pageable pageable);
}