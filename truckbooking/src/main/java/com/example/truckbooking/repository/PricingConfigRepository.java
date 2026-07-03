package com.example.truckbooking.repository;

import com.example.truckbooking.model.PricingConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PricingConfigRepository extends JpaRepository<PricingConfig, Long> {

    Optional<PricingConfig> findByVehicleTypeIgnoreCase(String vehicleType);

    boolean existsByVehicleTypeIgnoreCase(String vehicleType);
}
