package com.example.truckbooking.repository;

import com.example.truckbooking.model.DriverAvailability;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DriverAvailabilityRepository extends JpaRepository<DriverAvailability, Long> {

    List<DriverAvailability> findByDriverId(Long driverId);

    List<DriverAvailability> findByAvailabilityTypeAndStatus(String availabilityType, String status);
    
    List<DriverAvailability> findByStatus(String status);
}
