package com.stationery.requestservice.service;

import com.stationery.requestservice.dto.RequestCreateRequest;
import com.stationery.requestservice.dto.RequestResponse;
import com.stationery.requestservice.dto.RequestStatusUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RequestService {

    RequestResponse createRequest(RequestCreateRequest request, Long studentId);

    RequestResponse getRequestById(Long id);

    Page<RequestResponse> getRequestsByStudent(Long studentId, Pageable pageable);

    Page<RequestResponse> getAllRequests(Pageable pageable);

    Page<RequestResponse> getRequestsByStatus(String status, Pageable pageable);

    RequestResponse updateRequestStatus(Long id, RequestStatusUpdateRequest update, String adminEmail);
}