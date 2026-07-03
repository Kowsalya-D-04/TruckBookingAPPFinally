package com.example.truckbooking.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.truckbooking.model.Trip;

import java.util.List;
import java.util.Optional;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {
    Optional<Trip> findByLoadRequestId(Long loadRequestId);
    Optional<Trip> findByTripId(String tripId);
    List<Trip> findByTripStatus(String tripStatus);
    //Trip findByTripId(String tripId);
    @Query("SELECT t FROM Trip t WHERE t.driver.id = :driverId")
    List<Trip> findByDriverId(@Param("driverId") Long driverId);
    
    @Query("SELECT t FROM Trip t WHERE t.driver.id = :driverId AND t.tripStatus = :status")
    List<Trip> findByDriverIdAndStatus(@Param("driverId") Long driverId, @Param("status") String status);
}
