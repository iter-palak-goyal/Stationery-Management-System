package com.stationery.inventoryservice.service;

import com.stationery.inventoryservice.dto.StationeryItemRequest;
import com.stationery.inventoryservice.dto.StationeryItemResponse;
import com.stationery.inventoryservice.entity.Category;
import com.stationery.inventoryservice.entity.StationeryItem;
import com.stationery.inventoryservice.exception.ItemNotFoundException;
import com.stationery.inventoryservice.repository.StationeryItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventoryServiceImplTest {

    @Mock
    private StationeryItemRepository itemRepository;

    @InjectMocks
    private InventoryServiceImpl inventoryService;

    private StationeryItem mockItem;
    private StationeryItemRequest request;

    @BeforeEach
    void setUp() {
        mockItem = StationeryItem.builder()
                .id(1L)
                .name("A4 Paper")
                .category(Category.PAPER)
                .unit("Ream")
                .availableQuantity(100)
                .minimumQuantity(10)
                .updatedBy("admin@test.com")
                .build();

        request = new StationeryItemRequest(
                "A4 Paper", "PAPER", "Ream", 100, 10);
    }

    @Test
    void createItem_Success() {
        when(itemRepository.save(any(StationeryItem.class)))
                .thenReturn(mockItem);

        StationeryItemResponse response =
                inventoryService.createItem(request, "admin@test.com");

        assertNotNull(response);
        assertEquals("A4 Paper", response.getName());
        assertEquals("PAPER", response.getCategory());
        verify(itemRepository, times(1)).save(any(StationeryItem.class));
    }

    @Test
    void getItemById_Success() {
        when(itemRepository.findById(1L))
                .thenReturn(Optional.of(mockItem));

        StationeryItemResponse response = inventoryService.getItemById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("A4 Paper", response.getName());
    }

    @Test
    void getItemById_NotFound_ThrowsException() {
        when(itemRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ItemNotFoundException.class,
                () -> inventoryService.getItemById(99L));
    }

    @Test
    void updateItem_Success() {
        when(itemRepository.findById(1L))
                .thenReturn(Optional.of(mockItem));
        when(itemRepository.save(any(StationeryItem.class)))
                .thenReturn(mockItem);

        StationeryItemResponse response =
                inventoryService.updateItem(1L, request, "admin@test.com");

        assertNotNull(response);
        verify(itemRepository, times(1)).save(any(StationeryItem.class));
    }

    @Test
    void deleteItem_Success() {
        when(itemRepository.existsById(1L)).thenReturn(true);
        doNothing().when(itemRepository).deleteById(1L);

        inventoryService.deleteItem(1L);

        verify(itemRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteItem_NotFound_ThrowsException() {
        when(itemRepository.existsById(99L)).thenReturn(false);

        assertThrows(ItemNotFoundException.class,
                () -> inventoryService.deleteItem(99L));
    }

    @Test
    void deductQuantity_Success() {
        when(itemRepository.findById(1L))
                .thenReturn(Optional.of(mockItem));
        when(itemRepository.save(any(StationeryItem.class)))
                .thenReturn(mockItem);

        boolean result = inventoryService.deductQuantity(1L, 10);

        assertTrue(result);
    }

    @Test
    void deductQuantity_InsufficientStock_ReturnsFalse() {
        when(itemRepository.findById(1L))
                .thenReturn(Optional.of(mockItem));

        boolean result = inventoryService.deductQuantity(1L, 200);

        assertFalse(result);
    }
}