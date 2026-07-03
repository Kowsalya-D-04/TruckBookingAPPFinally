package com.example.truckbooking.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.truckbooking.model.LoadRequest;

import java.util.List;
import java.util.Optional;

@Repository
public interface LoadRequestRepository extends JpaRepository<LoadRequest, Long> {
    List<LoadRequest> findByCustomerId(Long customerId);
    List<LoadRequest> findByStatus(String status);
    Optional<LoadRequest> findByRequestId(String requestId);
}
