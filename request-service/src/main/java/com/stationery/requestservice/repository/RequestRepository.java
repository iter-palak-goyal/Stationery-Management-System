package com.stationery.requestservice.repository;

import com.stationery.requestservice.entity.Request;
import com.stationery.requestservice.entity.RequestStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RequestRepository extends JpaRepository<Request, Long> {

    // A student viewing their own request history
    Page<Request> findByStudentId(Long studentId, Pageable pageable);

    // An admin filtering by status (e.g. all PENDING requests)
    Page<Request> findByStatus(RequestStatus status, Pageable pageable);
}