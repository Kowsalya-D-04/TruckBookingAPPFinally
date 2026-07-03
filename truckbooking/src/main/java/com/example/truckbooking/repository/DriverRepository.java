package com.example.truckbooking.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.truckbooking.model.Driver;
import com.example.truckbooking.model.Truck;

import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    Optional<Driver> findByLicenseNumber(String licenseNumber);
    Optional<Driver> findByPhoneNumber(String phoneNumber);
    Optional<Driver> findByEmail(String email);
    Optional<Driver> findByTruckNumber(String truckNumber);
    Optional<Driver> findByPhoneNumberAndPassword(String phoneNumber, String password);
    boolean existsByLicenseNumber(String licenseNumber);
    boolean existsByPhoneNumber(String phoneNumber);
    boolean existsByEmail(String email);
	List<Driver> findByStatus(String string);
	
	
}

//package com.example.truckbooking.repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import com.example.truckbooking.model.Driver;
//
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public interface DriverRepository extends JpaRepository<Driver, Long> {
//
//    Optional<Driver> findByLicenseNumber(String licenseNumber);
//
//    Optional<Driver> findByPhoneNumber(String phoneNumber);
//
//    Optional<Driver> findByEmail(String email);
//
//    Optional<Driver> findByTruckNumber(String truckNumber);
//
//    Optional<Driver> findByPhoneNumberAndPassword(String phoneNumber, String password);
//
//    boolean existsByLicenseNumber(String licenseNumber);
//
//    boolean existsByPhoneNumber(String phoneNumber);
//
//    boolean existsByEmail(String email);
//
//    boolean existsByTruckNumber(String truckNumber);
//
//    List<Driver> findByStatus(String status);
//}

//package com.example.truckbooking.repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import com.example.truckbooking.model.Driver;
//
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public interface DriverRepository extends JpaRepository<Driver, Long> {
//
//    Optional<Driver> findByLicenseNumber(String licenseNumber);
//
//    Optional<Driver> findByPhoneNumber(String phoneNumber);
//
//    Optional<Driver> findByEmail(String email);
//
//    Optional<Driver> findByTruckNumber(String truckNumber);
//
//    Optional<Driver> findByPhoneNumberAndPassword(String phoneNumber, String password);
//
//    boolean existsByLicenseNumber(String licenseNumber);
//
//    boolean existsByPhoneNumber(String phoneNumber);
//
//    boolean existsByEmail(String email);
//
//    // ✅ THIS IS THE FIX
//    List<Driver> findByStatus(String status);
//
//    // (optional – better performance)
//    long countByStatus(String status);
//
//	boolean existsByTruckNumber(String truckNumber);
//}
//
//
//
//
//
