package com.stationery.requestservice.service;

import com.stationery.requestservice.client.InventoryClient;
import com.stationery.requestservice.dto.InventoryItemDto;
import com.stationery.requestservice.dto.RequestCreateRequest;
import com.stationery.requestservice.dto.RequestResponse;
import com.stationery.requestservice.dto.RequestStatusUpdateRequest;
import com.stationery.requestservice.entity.Request;
import com.stationery.requestservice.entity.RequestStatus;
import com.stationery.requestservice.exception.InsufficientStockException;
import com.stationery.requestservice.exception.InvalidRequestException;
import com.stationery.requestservice.exception.RequestNotFoundException;
import com.stationery.requestservice.repository.RequestRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RequestServiceImplTest {

    @Mock
    private RequestRepository requestRepository;

    @Mock
    private InventoryClient inventoryClient;

    @InjectMocks
    private RequestServiceImpl requestService;

    private Request mockRequest;
    private InventoryItemDto mockItem;

    @BeforeEach
    void setUp() {
        mockItem = new InventoryItemDto();
        mockItem.setId(1L);
        mockItem.setName("A4 Paper");
        mockItem.setAvailableQuantity(100);

        mockRequest = Request.builder()
                .studentId(10L)
                .itemId(1L)
                .itemName("A4 Paper")
                .quantity(5)
                .status(RequestStatus.PENDING)
                .reason("Need for project")
                .build();
    }

    @Test
    void createRequest_Success() {
        when(inventoryClient.getItemById(1L)).thenReturn(mockItem);
        when(requestRepository.save(any(Request.class))).thenReturn(mockRequest);

        RequestCreateRequest createRequest =
                new RequestCreateRequest(1L, 5, "Need for project");

        RequestResponse response = requestService.createRequest(createRequest, 10L);

        assertNotNull(response);
        assertEquals("PENDING", response.getStatus());
        assertEquals("A4 Paper", response.getItemName());
        verify(requestRepository, times(1)).save(any(Request.class));
    }

    @Test
    void getRequestById_NotFound_ThrowsException() {
        when(requestRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RequestNotFoundException.class,
                () -> requestService.getRequestById(99L));
    }

    @Test
    void updateRequestStatus_Approve_Success() {
        when(requestRepository.findById(anyLong())).thenReturn(Optional.of(mockRequest));
        when(inventoryClient.deductQuantity(anyLong(), any(Integer.class))).thenReturn(true);
        when(requestRepository.save(any(Request.class))).thenReturn(mockRequest);

        RequestStatusUpdateRequest update =
                new RequestStatusUpdateRequest("APPROVED", "Approved by admin");

        RequestResponse response =
                requestService.updateRequestStatus(1L, update, "admin@test.com");

        assertNotNull(response);
        verify(inventoryClient, times(1)).deductQuantity(anyLong(), any(Integer.class));
        verify(requestRepository, times(1)).save(any(Request.class));
    }

    @Test
    void updateRequestStatus_Approve_InsufficientStock_ThrowsException() {
        when(requestRepository.findById(anyLong())).thenReturn(Optional.of(mockRequest));
        when(inventoryClient.deductQuantity(anyLong(), any(Integer.class))).thenReturn(false);

        RequestStatusUpdateRequest update =
                new RequestStatusUpdateRequest("APPROVED", "Approved by admin");

        assertThrows(InsufficientStockException.class,
                () -> requestService.updateRequestStatus(1L, update, "admin@test.com"));
    }

    @Test
    void updateRequestStatus_Reject_Success() {
        when(requestRepository.findById(anyLong())).thenReturn(Optional.of(mockRequest));
        when(requestRepository.save(any(Request.class))).thenReturn(mockRequest);

        RequestStatusUpdateRequest update =
                new RequestStatusUpdateRequest("REJECTED", "Out of budget");

        RequestResponse response =
                requestService.updateRequestStatus(1L, update, "admin@test.com");

        assertNotNull(response);
        verify(inventoryClient, never()).deductQuantity(anyLong(), any(Integer.class));
    }

    @Test
    void updateRequestStatus_AlreadyProcessed_ThrowsException() {
        mockRequest.setStatus(RequestStatus.APPROVED);
        when(requestRepository.findById(anyLong())).thenReturn(Optional.of(mockRequest));

        RequestStatusUpdateRequest update =
                new RequestStatusUpdateRequest("REJECTED", "Too late");

        assertThrows(InvalidRequestException.class,
                () -> requestService.updateRequestStatus(1L, update, "admin@test.com"));
    }
}