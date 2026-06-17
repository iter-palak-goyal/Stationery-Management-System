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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class RequestServiceImpl implements RequestService {

    @Autowired
    private RequestRepository requestRepository;

    @Autowired
    private InventoryClient inventoryClient;

    @Override
    public RequestResponse createRequest(RequestCreateRequest createRequest, Long studentId) {

        // Validate the item exists by calling inventory-service via Feign
        InventoryItemDto item = inventoryClient.getItemById(createRequest.getItemId());
        if (item == null) {
            throw new InvalidRequestException(
                    "Item not found with id: " + createRequest.getItemId());
        }

        Request request = Request.builder()
                .studentId(studentId)
                .itemId(createRequest.getItemId())
                .itemName(item.getName())
                .quantity(createRequest.getQuantity())
                .reason(createRequest.getReason())
                .status(RequestStatus.PENDING)
                .build();

        Request saved = requestRepository.save(request);
        return mapToResponse(saved);
    }

    @Override
    public RequestResponse getRequestById(Long id) {
        Request request = requestRepository.findById(id)
                .orElseThrow(() -> new RequestNotFoundException(
                        "Request not found with id: " + id));
        return mapToResponse(request);
    }

    @Override
    public Page<RequestResponse> getRequestsByStudent(Long studentId, Pageable pageable) {
        return requestRepository.findByStudentId(studentId, pageable)
                .map(this::mapToResponse);
    }

    @Override
    public Page<RequestResponse> getAllRequests(Pageable pageable) {
        return requestRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Override
    public Page<RequestResponse> getRequestsByStatus(String status, Pageable pageable) {
        RequestStatus requestStatus = RequestStatus.valueOf(status.toUpperCase());
        return requestRepository.findByStatus(requestStatus, pageable)
                .map(this::mapToResponse);
    }

    @Override
    public RequestResponse updateRequestStatus(Long id, RequestStatusUpdateRequest update,
                                                String adminEmail) {

        Request request = requestRepository.findById(id)
                .orElseThrow(() -> new RequestNotFoundException(
                        "Request not found with id: " + id));

        if (request.getStatus() != RequestStatus.PENDING) {
            throw new InvalidRequestException(
                    "Request has already been processed with status: " + request.getStatus());
        }

        RequestStatus newStatus = RequestStatus.valueOf(update.getStatus().toUpperCase());

        if (newStatus == RequestStatus.APPROVED) {
            // Deduct stock in inventory-service via Feign before approving
            Boolean deducted = inventoryClient.deductQuantity(
                    request.getItemId(), request.getQuantity());

            if (deducted == null || !deducted) {
                throw new InsufficientStockException(
                        "Not enough stock available to approve this request");
            }
        }

        request.setStatus(newStatus);
        request.setAdminRemarks(update.getAdminRemarks());
        request.setProcessedAt(java.time.LocalDateTime.now());
        request.setProcessedBy(adminEmail);

        Request updated = requestRepository.save(request);
        return mapToResponse(updated);
    }

    private RequestResponse mapToResponse(Request request) {
        return RequestResponse.builder()
                .id(request.getId())
                .studentId(request.getStudentId())
                .itemId(request.getItemId())
                .itemName(request.getItemName())
                .quantity(request.getQuantity())
                .status(request.getStatus().name())
                .reason(request.getReason())
                .adminRemarks(request.getAdminRemarks())
                .requestedAt(request.getRequestedAt())
                .processedAt(request.getProcessedAt())
                .processedBy(request.getProcessedBy())
                .build();
    }
}