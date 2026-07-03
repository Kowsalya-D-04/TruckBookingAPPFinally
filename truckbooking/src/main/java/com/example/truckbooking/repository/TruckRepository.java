package com.example.truckbooking.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.truckbooking.model.Truck;

import java.util.List;
import java.util.Optional;


@Repository
public interface TruckRepository extends JpaRepository<Truck, Long> {
//    Truck findByTruckNumber(String truckNumber);
//	  Trip findByTripId(String tripId);
    Optional<Truck> findByTruckNumber(String truckNumber);
	List<Truck> findByStatus(String string);

	List<Truck> findByTruckNumberContainingIgnoreCase(String truckNumber);

	boolean existsByTruckNumber(String string);
}

