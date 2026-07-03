//package com.example.truckbooking.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.example.truckbooking.model.Customer;
//import com.example.truckbooking.model.Driver;
//import com.example.truckbooking.model.LoadRequest;
//import com.example.truckbooking.model.Payment;
//import com.example.truckbooking.model.Trip;
//import com.example.truckbooking.model.Truck;
//import com.example.truckbooking.repository.CustomerRepository;
//import com.example.truckbooking.repository.DriverRepository;
//import com.example.truckbooking.repository.LoadRequestRepository;
//import com.example.truckbooking.repository.PaymentRepository;
//import com.example.truckbooking.repository.TripRepository;
//import com.example.truckbooking.repository.TruckRepository;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@Service
//@Transactional
//public class AdminService {
//    
//    @Autowired
//    private CustomerRepository customerRepository;
//    
//    @Autowired
//    private DriverRepository driverRepository;
//    
//    @Autowired
//    private LoadRequestRepository loadRequestRepository;
//    
//    @Autowired
//    private TripRepository tripRepository;
//    
//    @Autowired
//    private PaymentRepository paymentRepository;
//    
//    @Autowired
//    private TruckRepository truckRepository;
//    
//    // Screen 1: Admin Login
//    public Map<String, Object> adminLogin(String username, String password) {
//        Map<String, Object> response = new HashMap<>();
//        
//        // Hardcoded admin credentials (in production, use database)
//        if ("admin".equals(username) && "admin123".equals(password)) {
//            response.put("success", true);
//            response.put("message", "Admin login successful");
//            response.put("token", "admin-token-" + System.currentTimeMillis());
//        } else {
//            response.put("success", false);
//            response.put("message", "Invalid admin credentials");
//        }
//        
//        return response;
//    }
//    
//    // Screen 2: Dashboard Overview
//    public Map<String, Object> getDashboardSummary() {
//        Map<String, Object> response = new HashMap<>();
//        
//        LocalDate today = LocalDate.now();
//        
//        // Loads Requested Today
//        List<LoadRequest> todayRequests = loadRequestRepository.findAll()
//                .stream()
//                .filter(req -> req.getCreatedAt() != null && 
//                              req.getCreatedAt().toLocalDate().equals(today))
//                .toList();
//        
//        // Active Drivers
//        List<Driver> activeDrivers = driverRepository.findByStatus("ACTIVE");
//        
//        // Available Trucks
//        List<Truck> availableTrucks = truckRepository.findByStatus("AVAILABLE");
//        
//        // Trips Today
//        List<Trip> todayTrips = tripRepository.findAll()
//                .stream()
//                .filter(trip -> trip.getStartTime() != null && 
//                              trip.getStartTime().toLocalDate().equals(today))
//                .toList();
//        
//        // Total counts
//        long totalCustomers = customerRepository.count();
//        long totalDrivers = driverRepository.count();
//        long totalTrucks = truckRepository.count();
//        
//        // Pending load requests
//        List<LoadRequest> pendingRequests = loadRequestRepository.findByStatus("PENDING");
//        
//        // Revenue today
//        List<Payment> todayPayments = paymentRepository.findAll()
//                .stream()
//                .filter(payment -> payment.getPaymentTime() != null && 
//                                 payment.getPaymentTime().toLocalDate().equals(today))
//                .toList();
//        
//        double todayRevenue = todayPayments.stream()
//                .filter(p -> "SUCCESS".equals(p.getPaymentStatus()))
//                .mapToDouble(Payment::getAmount)
//                .sum();
//        
//        response.put("loadsRequested", todayRequests.size());
//        response.put("driversActive", activeDrivers.size());
//        response.put("trucksAvailable", availableTrucks.size());
//        response.put("tripsToday", todayTrips.size());
//        response.put("totalCustomers", totalCustomers);
//        response.put("totalDrivers", totalDrivers);
//        response.put("totalTrucks", totalTrucks);
//        response.put("pendingRequests", pendingRequests.size());
//        response.put("todayRevenue", todayRevenue);
//        
//        return response;
//    }
//    
//    // Screen 3: Pending Load Requests
//    public Map<String, Object> getPendingLoadRequests() {
//        Map<String, Object> response = new HashMap<>();
//        
//        List<LoadRequest> pendingRequests = loadRequestRepository.findByStatus("PENDING");
//        List<Map<String, Object>> requestList = new ArrayList<>();
//        
//        for (LoadRequest request : pendingRequests) {
//            Map<String, Object> requestMap = new HashMap<>();
//            requestMap.put("id", request.getId());
//            requestMap.put("requestId", request.getRequestId());
//            requestMap.put("customer", request.getCustomer() != null ? request.getCustomer().getName() : "Unknown");
//            requestMap.put("customerId", request.getCustomer() != null ? request.getCustomer().getId() : null);
//            requestMap.put("loadType", request.getLoadType());
//            requestMap.put("pickup", request.getPickupLocation());
//            requestMap.put("drop", request.getDropLocation());
//            requestMap.put("weight", request.getWeight());
//            requestMap.put("status", request.getStatus());
//            requestMap.put("createdAt", request.getCreatedAt());
//            
//            requestList.add(requestMap);
//        }
//        
//        response.put("success", true);
//        response.put("requests", requestList);
//        response.put("count", requestList.size());
//        
//        return response;
//    }
//    
//    // Screen 4: Assign Driver + Truck
//    public Map<String, Object> assignDriverAndTruck(Long loadRequestId, Map<String, Object> assignmentData) {
//        Map<String, Object> response = new HashMap<>();
//        
//        Long driverId = Long.valueOf(assignmentData.get("driverId").toString());
//        String truckNumber = (String) assignmentData.get("truckNumber");
//        
//        LoadRequest loadRequest = loadRequestRepository.findById(loadRequestId).orElse(null);
//        Driver driver = driverRepository.findById(driverId).orElse(null);
//        Truck truck = truckRepository.findByTruckNumber(truckNumber).orElse(null);
//        
//        if (loadRequest == null) {
//            response.put("success", false);
//            response.put("message", "Load request not found");
//            return response;
//        }
//        
//        if (driver == null) {
//            response.put("success", false);
//            response.put("message", "Driver not found");
//            return response;
//        }
//        
//        if (truck == null) {
//            response.put("success", false);
//            response.put("message", "Truck not found");
//            return response;
//        }
//        
//        // Check if truck is available
//        if (!"AVAILABLE".equals(truck.getStatus()) && !"ASSIGNED".equals(truck.getStatus())) {
//            response.put("success", false);
//            response.put("message", "Truck is not available. Current status: " + truck.getStatus());
//            return response;
//        }
//        
//        // Create trip
//        Trip trip = new Trip();
//        String tripId = "TRIP" + (100 + tripRepository.count());
//        trip.setTripId(tripId);
//        trip.setTruckNumber(truckNumber);
//        trip.setDriverName(driver.getFullName());
//        trip.setDriverPhone(driver.getPhoneNumber());
//        trip.setDriver(driver);
//        trip.setLoadRequest(loadRequest);
//        trip.setTripStatus("ASSIGNED");
//        trip.setPickupLocation(loadRequest.getPickupLocation());
//        trip.setDropLocation(loadRequest.getDropLocation());
//        trip.setLoadType(loadRequest.getLoadType());
//        trip.setWeight(loadRequest.getWeight());
//        trip.setPickupTime("10:30 AM");
//        
//        Trip savedTrip = tripRepository.save(trip);
//        
//        // Update load request status
//        loadRequest.setStatus("ASSIGNED");
//        loadRequestRepository.save(loadRequest);
//        
//        // Update driver status
//        driver.setStatus("ASSIGNED");
//        driverRepository.save(driver);
//        
//        // Update truck status
//        truck.setStatus("ASSIGNED");
//        truck.setDriverAssigned(driver.getFullName());
//        truckRepository.save(truck);
//        
//        response.put("success", true);
//        response.put("message", "Driver and truck assigned successfully");
//        response.put("tripId", savedTrip.getTripId());
//        response.put("driverName", driver.getFullName());
//        response.put("truckNumber", truckNumber);
//        response.put("tripEntityId", savedTrip.getId());
//        response.put("loadRequestId", loadRequest.getId());
//        
//        return response;
//    }
////   @Transactional
////    public Map<String, Object> assignDriverAndTruck(
////            Long loadRequestId,
////            Map<String, Object> data) {
////
////        Map<String, Object> res = new HashMap<>();
////
////        LoadRequest load = loadRequestRepository.findById(loadRequestId)
////                .orElseThrow(() -> new RuntimeException("LoadRequest NOT FOUND"));
////
////        Long driverId = Long.valueOf(data.get("driverId").toString());
////        String truckNumber = data.get("truckNumber").toString();
////
////        Driver driver = driverRepository.findById(driverId)
////                .orElseThrow(() -> new RuntimeException("Driver NOT FOUND"));
////
////        Truck truck = truckRepository.findByTruckNumber(truckNumber)
////                .orElseThrow(() -> new RuntimeException("Truck NOT FOUND"));
////
////        Trip trip = new Trip();
////        trip.setLoadRequest(load);
////        trip.setDriver(driver);
////        trip.setTruckNumber(truckNumber);
////        trip.setStatus("ASSIGNED");
////        trip.setDriverName("Arun Kumar");
////        trip.setDriverPhone("9876512346");
////        trip.setStartTime(LocalDateTime.now());
////        trip.setEndTime(LocalDateTime.now().plusHours(2));
////        trip.setTripId("TRIP100");
////        trip.setTripStatus("ASSIGNED");
////        trip.setTruckNumber("KA-03-5566");
////        trip.setDropLocation("Koyambedu");
////        trip.setLoadType("Vegetables");
////        trip.setPickupLocation("Harur");
////        tripRepository.save(trip);
////
////        driver.setStatus("ASSIGNED");
////        driverRepository.save(driver);
////
////        truck.setStatus("ON_TRIP");
////        truck.setDriverAssigned(driver.getId());
////        truckRepository.save(truck);
////
////        res.put("success", true);
////        res.put("tripId", trip.getId());
////        return res;
////    }
//
//    
//    // Screen 5: Drivers List
//    public Map<String, Object> getAllDrivers() {
//        Map<String, Object> response = new HashMap<>();
//        
//        List<Driver> drivers = driverRepository.findAll();
//        List<Map<String, Object>> driverList = new ArrayList<>();
//        
//        for (Driver driver : drivers) {
//            Map<String, Object> driverMap = new HashMap<>();
//            driverMap.put("id", driver.getId());
//            driverMap.put("fullName", driver.getFullName());
//            driverMap.put("phoneNumber", driver.getPhoneNumber());
//            driverMap.put("licenseNumber", driver.getLicenseNumber());
//            driverMap.put("truckNumber", driver.getTruckNumber());
//            driverMap.put("status", driver.getStatus());
//            
//            // Get trip count for this driver
//            List<Trip> driverTrips = tripRepository.findByDriverId(driver.getId());
//            driverMap.put("totalTrips", driverTrips.size());
//            
//            // Get current trip if any
//            String currentTrip = driverTrips.stream()
//                    .filter(t -> "ASSIGNED".equals(t.getTripStatus()) || 
//                                 "IN_PROGRESS".equals(t.getTripStatus()) || 
//                                 "PICKUP_REACHED".equals(t.getTripStatus()))
//                    .map(Trip::getTripId)
//                    .findFirst()
//                    .orElse(null);
//            driverMap.put("currentTrip", currentTrip);
//            
//            driverList.add(driverMap);
//        }
//        
//        response.put("success", true);
//        response.put("drivers", driverList);
//        response.put("count", driverList.size());
//        
//        return response;
//    }
//    
//    // Screen 6: Trucks List
//    public Map<String, Object> getAllTrucks() {
//        Map<String, Object> response = new HashMap<>();
//        
//        List<Truck> trucks = truckRepository.findAll();
//        List<Map<String, Object>> truckList = new ArrayList<>();
//        
//        for (Truck truck : trucks) {
//            Map<String, Object> truckMap = new HashMap<>();
//            truckMap.put("id", truck.getId());
//            truckMap.put("truckNumber", truck.getTruckNumber());
//            truckMap.put("truckType", truck.getTruckType());
//            truckMap.put("status", truck.getStatus());
//            truckMap.put("driverAssigned", truck.getDriverAssigned());
//            
//            // Find current trip for this truck
//            List<Trip> trips = tripRepository.findAll()
//                    .stream()
//                    .filter(t -> truck.getTruckNumber().equals(t.getTruckNumber()) && 
//                               !"COMPLETED".equals(t.getTripStatus()))
//                    .toList();
//            
//            if (!trips.isEmpty()) {
//                Trip currentTrip = trips.get(0);
//                truckMap.put("currentTripId", currentTrip.getTripId());
//                truckMap.put("currentLocation", currentTrip.getPickupLocation());
//                truckMap.put("destination", currentTrip.getDropLocation());
//            }
//            
//            truckList.add(truckMap);
//        }
//        
//        response.put("success", true);
//        response.put("trucks", truckList);
//        response.put("count", truckList.size());
//        
//        return response;
//    }
//    
//    // Screen 7: Customer List
//    public Map<String, Object> getAllCustomers() {
//        Map<String, Object> response = new HashMap<>();
//        
//        List<Customer> customers = customerRepository.findAll();
//        List<Map<String, Object>> customerList = new ArrayList<>();
//        
//        for (Customer customer : customers) {
//            Map<String, Object> customerMap = new HashMap<>();
//            customerMap.put("id", customer.getId());
//            customerMap.put("name", customer.getName());
//            customerMap.put("phoneNumber", customer.getPhoneNumber());
//            
//            // Calculate total trips
//            List<LoadRequest> customerRequests = loadRequestRepository.findByCustomerId(customer.getId());
//            long totalTrips = customerRequests.stream()
//                    .filter(req -> "COMPLETED".equals(req.getStatus()))
//                    .count();
//            
//            customerMap.put("totalTrips", totalTrips);
//            
//            // Calculate total spent
//            double totalSpent = customerRequests.stream()
//                    .flatMap(req -> {
//                        Trip trip = tripRepository.findByLoadRequestId(req.getId()).orElse(null);
//                        if (trip != null) {
//                            Payment payment = paymentRepository.findByTripId(trip.getId()).orElse(null);
//                            return payment != null ? java.util.stream.Stream.of(payment.getAmount()) : 
//                                                   java.util.stream.Stream.empty();
//                        }
//                        return java.util.stream.Stream.empty();
//                    })
//                    .mapToDouble(Double::doubleValue)
//                    .sum();
//            
//            customerMap.put("totalSpent", totalSpent);
//            
//            // Get last trip date
//            LocalDateTime lastTripDate = customerRequests.stream()
//                    .map(LoadRequest::getCreatedAt)
//                    .max(LocalDateTime::compareTo)
//                    .orElse(null);
//            
//            customerMap.put("lastTrip", lastTripDate);
//            
//            customerList.add(customerMap);
//        }
//        
//        response.put("success", true);
//        response.put("customers", customerList);
//        response.put("count", customerList.size());
//        
//        return response;
//    }
//    
//    // Screen 8: Payments
//    public Map<String, Object> getAllPayments() {
//        Map<String, Object> response = new HashMap<>();
//        
//        List<Payment> payments = paymentRepository.findAll();
//        List<Map<String, Object>> paymentList = new ArrayList<>();
//        
//        for (Payment payment : payments) {
//            Map<String, Object> paymentMap = new HashMap<>();
//            paymentMap.put("paymentId", payment.getPaymentId());
//            paymentMap.put("amount", payment.getAmount());
//            paymentMap.put("mode", payment.getPaymentMode());
//            paymentMap.put("status", payment.getPaymentStatus());
//            paymentMap.put("paymentTime", payment.getPaymentTime());
//            
//            // Get trip and load request details
//            Trip trip = payment.getTrip();
//            if (trip != null) {
//                paymentMap.put("tripId", trip.getTripId());
//                
//                LoadRequest loadRequest = trip.getLoadRequest();
//                if (loadRequest != null) {
//                    paymentMap.put("loadId", loadRequest.getRequestId());
//                    
//                    Customer customer = loadRequest.getCustomer();
//                    if (customer != null) {
//                        paymentMap.put("customer", customer.getName());
//                        paymentMap.put("customerPhone", customer.getPhoneNumber());
//                    }
//                }
//            }
//            
//            paymentList.add(paymentMap);
//        }
//        
//        // Sort by payment time (newest first)
//        paymentList.sort((a, b) -> {
//            LocalDateTime timeA = (LocalDateTime) a.get("paymentTime");
//            LocalDateTime timeB = (LocalDateTime) b.get("paymentTime");
//            return timeB.compareTo(timeA);
//        });
//        
//        // Calculate statistics
//        double totalRevenue = payments.stream()
//                .filter(p -> "SUCCESS".equals(p.getPaymentStatus()))
//                .mapToDouble(Payment::getAmount)
//                .sum();
//        
//        long pendingPayments = payments.stream()
//                .filter(p -> "PENDING".equals(p.getPaymentStatus()))
//                .count();
//        
//        long successfulPayments = payments.stream()
//                .filter(p -> "SUCCESS".equals(p.getPaymentStatus()))
//                .count();
//        
//        response.put("success", true);
//        response.put("payments", paymentList);
//        response.put("totalRevenue", totalRevenue);
//        response.put("totalTransactions", payments.size());
//        response.put("successfulTransactions", successfulPayments);
//        response.put("pendingTransactions", pendingPayments);
//        
//        return response;
//    }
//    
//    // Additional Admin Methods
//    
//    // Get all load requests (not just pending)
//    public Map<String, Object> getAllLoadRequests() {
//        Map<String, Object> response = new HashMap<>();
//        
//        List<LoadRequest> allRequests = loadRequestRepository.findAll();
//        List<Map<String, Object>> requestList = new ArrayList<>();
//        
//        for (LoadRequest request : allRequests) {
//            Map<String, Object> requestMap = new HashMap<>();
//            requestMap.put("id", request.getId());
//            requestMap.put("requestId", request.getRequestId());
//            requestMap.put("customer", request.getCustomer() != null ? request.getCustomer().getName() : "Unknown");
//            requestMap.put("loadType", request.getLoadType());
//            requestMap.put("pickup", request.getPickupLocation());
//            requestMap.put("drop", request.getDropLocation());
//            requestMap.put("weight", request.getWeight());
//            requestMap.put("status", request.getStatus());
//            requestMap.put("createdAt", request.getCreatedAt());
//            
//            // Get trip details if assigned
//            Trip trip = tripRepository.findByLoadRequestId(request.getId()).orElse(null);
//            if (trip != null) {
//                requestMap.put("tripId", trip.getTripId());
//                requestMap.put("driver", trip.getDriverName());
//                requestMap.put("truckNumber", trip.getTruckNumber());
//            }
//            
//            requestList.add(requestMap);
//        }
//        
//        response.put("success", true);
//        response.put("requests", requestList);
//        response.put("count", requestList.size());
//        
//        return response;
//    }
//    
//    // Get active drivers
//    public Map<String, Object> getActiveDrivers() {
//        Map<String, Object> response = new HashMap<>();
//        
//        List<Driver> activeDrivers = driverRepository.findByStatus("ACTIVE");
//        List<Map<String, Object>> driverList = new ArrayList<>();
//        
//        for (Driver driver : activeDrivers) {
//            Map<String, Object> driverMap = new HashMap<>();
//            driverMap.put("id", driver.getId());
//            driverMap.put("fullName", driver.getFullName());
//            driverMap.put("phoneNumber", driver.getPhoneNumber());
//            driverMap.put("truckNumber", driver.getTruckNumber());
//            driverMap.put("status", driver.getStatus());
//            
//            driverList.add(driverMap);
//        }
//        
//        response.put("success", true);
//        response.put("drivers", driverList);
//        
//        return response;
//    }
//    
//    // Get available trucks
//    public Map<String, Object> getAvailableTrucks() {
//        Map<String, Object> response = new HashMap<>();
//        
//        List<Truck> availableTrucks = truckRepository.findByStatus("AVAILABLE");
//        List<Map<String, Object>> truckList = new ArrayList<>();
//        
//        for (Truck truck : availableTrucks) {
//            Map<String, Object> truckMap = new HashMap<>();
//            truckMap.put("id", truck.getId());
//            truckMap.put("truckNumber", truck.getTruckNumber());
//            truckMap.put("truckType", truck.getTruckType());
//            truckMap.put("status", truck.getStatus());
//            
//            truckList.add(truckMap);
//        }
//        
//        response.put("success", true);
//        response.put("trucks", truckList);
//        
//        return response;
//    }
//    
//    // Add new driver
//    public Map<String, Object> addDriver(Map<String, Object> driverData) {
//        Map<String, Object> response = new HashMap<>();
//        
//        // Check if phone number exists
//        if (driverRepository.existsByPhoneNumber((String) driverData.get("phoneNumber"))) {
//            response.put("success", false);
//            response.put("message", "Phone number already registered");
//            return response;
//        }
//        
//        // Check if license number exists
//        if (driverRepository.existsByLicenseNumber((String) driverData.get("licenseNumber"))) {
//            response.put("success", false);
//            response.put("message", "License number already registered");
//            return response;
//        }
//        
//        // Create driver
//        Driver driver = new Driver();
//        driver.setFullName((String) driverData.get("fullName"));
//        driver.setPhoneNumber((String) driverData.get("phoneNumber"));
//        driver.setPassword((String) driverData.get("password"));
//        driver.setLicenseNumber((String) driverData.get("licenseNumber"));
//        driver.setTruckNumber((String) driverData.get("truckNumber"));
//        driver.setStatus("ACTIVE");
//        
//        Driver savedDriver = driverRepository.save(driver);
//        
//        response.put("success", true);
//        response.put("message", "Driver added successfully");
//        response.put("driverId", savedDriver.getId());
//        
//        return response;
//    }
//    
//    // Add new truck
//    public Map<String, Object> addTruck(Map<String, Object> truckData) {
//        Map<String, Object> response = new HashMap<>();
//        
//        // Check if truck number exists
//        if (truckRepository.existsByTruckNumber((String) truckData.get("truckNumber"))) {
//            response.put("success", false);
//            response.put("message", "Truck number already exists");
//            return response;
//        }
//        
//        // Create truck
//        Truck truck = new Truck();
//        truck.setTruckNumber((String) truckData.get("truckNumber"));
//        truck.setTruckType((String) truckData.get("truckType"));
//        truck.setStatus("AVAILABLE");
//        
//        Truck savedTruck = truckRepository.save(truck);
//        
//        response.put("success", true);
//        response.put("message", "Truck added successfully");
//        response.put("truckId", savedTruck.getId());
//        
//        return response;
//    }
//    
//    // Get payment statistics
//    public Map<String, Object> getPaymentStatistics() {
//        Map<String, Object> response = new HashMap<>();
//        
//        List<Payment> payments = paymentRepository.findAll();
//        
//        // Calculate by payment mode
//        Map<String, Double> revenueByMode = new HashMap<>();
//        Map<String, Long> countByMode = new HashMap<>();
//        
//        for (Payment payment : payments) {
//            if ("SUCCESS".equals(payment.getPaymentStatus())) {
//                String mode = payment.getPaymentMode();
//                revenueByMode.put(mode, revenueByMode.getOrDefault(mode, 0.0) + payment.getAmount());
//                countByMode.put(mode, countByMode.getOrDefault(mode, 0L) + 1);
//            }
//        }
//        
//        // Calculate daily revenue for last 7 days
//        Map<String, Double> dailyRevenue = new HashMap<>();
//        LocalDate today = LocalDate.now();
//        
//        for (int i = 0; i < 7; i++) {
//            LocalDate date = today.minusDays(i);
//            final LocalDate finalDate = date;
//            
//            double dayRevenue = payments.stream()
//                    .filter(p -> p.getPaymentTime() != null && 
//                                p.getPaymentTime().toLocalDate().equals(finalDate) &&
//                                "SUCCESS".equals(p.getPaymentStatus()))
//                    .mapToDouble(Payment::getAmount)
//                    .sum();
//            
//            dailyRevenue.put(date.toString(), dayRevenue);
//        }
//        
//        response.put("success", true);
//        response.put("totalRevenue", revenueByMode.values().stream().mapToDouble(Double::doubleValue).sum());
//        response.put("revenueByMode", revenueByMode);
//        response.put("transactionsByMode", countByMode);
//        response.put("dailyRevenue", dailyRevenue);
//        response.put("totalTransactions", payments.size());
//        
//        return response;
//    }
//}

package com.example.truckbooking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.truckbooking.model.DriverAvailability;
import com.example.truckbooking.model.*;
import com.example.truckbooking.repository.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;


@Service
@Transactional
public class AdminService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private LoadRequestRepository loadRequestRepository;

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private PaymentRepository paymentRepository;
    
    @Autowired
    private PricingConfigRepository pricingConfigRepository;
    
    @Autowired
    private DriverAvailabilityRepository driverAvailabilityRepository;

    // ================= ADMIN LOGIN =================
    public Map<String, Object> adminLogin(String username, String password) {
        Map<String, Object> res = new HashMap<>();
        if ("admin".equals(username) && "admin123".equals(password)) {
            res.put("success", true);
            res.put("token", "admin-" + System.currentTimeMillis());
        } else {
            res.put("success", false);
            res.put("message", "Invalid credentials");
        }
        return res;
    }

    // ================= DASHBOARD =================
    public Map<String, Object> getDashboardSummary() {
        Map<String, Object> res = new HashMap<>();
        LocalDate today = LocalDate.now();

        long loadsToday = loadRequestRepository.findAll().stream()
                .filter(l -> l.getCreatedAt() != null &&
                        l.getCreatedAt().toLocalDate().equals(today))
                .count();

        long activeDrivers = driverRepository.findByStatus("ACTIVE").size();

        long tripsToday = tripRepository.findAll().stream()
                .filter(t -> t.getStartTime() != null &&
                        t.getStartTime().toLocalDate().equals(today))
                .count();

        double todayRevenue = paymentRepository.findAll().stream()
                .filter(p -> "SUCCESS".equals(p.getPaymentStatus()) &&
                        p.getPaymentTime() != null &&
                        p.getPaymentTime().toLocalDate().equals(today))
                .mapToDouble(Payment::getAmount)
                .sum();

        res.put("loadsRequested", loadsToday);
        res.put("activeDrivers", activeDrivers);
        res.put("tripsToday", tripsToday);
        res.put("totalDrivers", driverRepository.count());
        res.put("totalCustomers", customerRepository.count());
        res.put("pendingLoads", loadRequestRepository.findByStatus("PENDING").size());
        res.put("todayRevenue", todayRevenue);

        return res;
    }

    // ================= PENDING LOADS =================
    public Map<String, Object> getPendingLoadRequests() {
        Map<String, Object> res = new HashMap<>();
        List<Map<String, Object>> list = new ArrayList<>();

        for (LoadRequest lr : loadRequestRepository.findByStatus("PENDING")) {
            Map<String, Object> m = new HashMap<>();
            m.put("id", lr.getId());
            m.put("requestId", lr.getRequestId());
            m.put("pickup", lr.getPickupLocation());
            m.put("drop", lr.getDropLocation());
            m.put("loadType", lr.getLoadType());
            m.put("weight", lr.getWeight());
            m.put("customer", lr.getCustomer().getName());
            list.add(m);
        }

        res.put("success", true);
        res.put("requests", list);
        return res;
    }

    // ================= ASSIGN DRIVER =================
    public Map<String, Object> assignDriver(Long loadRequestId, Long driverId) {

        LoadRequest load = loadRequestRepository.findById(loadRequestId)
                .orElseThrow(() -> new RuntimeException("Load not found"));

        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        if (!"ACTIVE".equals(driver.getStatus())) {
            return Map.of("success", false, "message", "Driver not available");
        }

        Trip trip = new Trip();
        trip.setTripId("TRIP" + (1000 + tripRepository.count()));
        trip.setDriver(driver);
        trip.setDriverName(driver.getFullName());
        trip.setDriverPhone(driver.getPhoneNumber());
        trip.setTruckNumber(driver.getTruckNumber());
        trip.setLoadRequest(load);
        trip.setPickupLocation(load.getPickupLocation());
        trip.setDropLocation(load.getDropLocation());
        trip.setLoadType(load.getLoadType());
        trip.setWeight(load.getWeight());
        trip.setTripStatus("ASSIGNED");
        trip.setPickupTime("10:30 AM");

        Trip savedTrip = tripRepository.save(trip);

        driver.setStatus("ASSIGNED");
        driverRepository.save(driver);

        load.setStatus("ASSIGNED");
        loadRequestRepository.save(load);

        Map<String, Object> customerDetailsForDriver = new HashMap<>();
        customerDetailsForDriver.put("customerName", load.getCustomer().getName());
        customerDetailsForDriver.put("customerPhone", load.getCustomer().getPhoneNumber());
        customerDetailsForDriver.put("pickupLocation", load.getPickupLocation());
        customerDetailsForDriver.put("dropLocation", load.getDropLocation());
        customerDetailsForDriver.put("loadType", load.getLoadType());
        customerDetailsForDriver.put("weight", load.getWeight());

        Map<String, Object> driverDetailsForCustomer = new HashMap<>();
        driverDetailsForCustomer.put("driverName", driver.getFullName());
        driverDetailsForCustomer.put("driverPhone", driver.getPhoneNumber());
        driverDetailsForCustomer.put("truckNumber", driver.getTruckNumber());
        driverDetailsForCustomer.put("truckType", driver.getTruckType());
        driverDetailsForCustomer.put("status", "ASSIGNED");

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Load matched and driver assigned successfully");
        response.put("tripId", savedTrip.getTripId());
        response.put("tripEntityId", savedTrip.getId());
        response.put("customerDetailsForDriver", customerDetailsForDriver);
        response.put("driverDetailsForCustomer", driverDetailsForCustomer);

        return response;
    }
    public Map<String, Object> matchDriversForLoad(Long loadRequestId) {

        Map<String, Object> response = new HashMap<>();

        LoadRequest load = loadRequestRepository.findById(loadRequestId).orElse(null);

        if (load == null) {
            response.put("success", false);
            response.put("message", "Load request not found");
            return response;
        }

        List<DriverAvailability> availableDrivers =
                driverAvailabilityRepository.findByStatus("AVAILABLE");

        List<Map<String, Object>> matches = new ArrayList<>();

        for (DriverAvailability av : availableDrivers) {

            boolean routeMatch =
                    av.getCurrentLocation() != null &&
                    av.getDestinationLocation() != null &&
                    av.getCurrentLocation().equalsIgnoreCase(load.getPickupLocation()) &&
                    av.getDestinationLocation().equalsIgnoreCase(load.getDropLocation());

            boolean partialMatch =
                    av.getRouteDetails() != null &&
                    av.getRouteDetails().toLowerCase().contains(load.getPickupLocation().toLowerCase()) &&
                    av.getRouteDetails().toLowerCase().contains(load.getDropLocation().toLowerCase());

            boolean weightMatch =
                    av.getAvailableWeight() == null ||
                    load.getWeight() == null ||
                    av.getAvailableWeight() >= load.getWeight();

            if ((routeMatch || partialMatch) && weightMatch) {

                Map<String, Object> m = new HashMap<>();
                m.put("availabilityId", av.getId());
                m.put("driverId", av.getDriverId());
                m.put("driverName", av.getDriverName());
                m.put("driverPhone", av.getPhoneNumber());
                m.put("truckNumber", av.getTruckNumber());
                m.put("truckType", av.getTruckType());
                m.put("availabilityType", av.getAvailabilityType());
                m.put("currentLocation", av.getCurrentLocation());
                m.put("destinationLocation", av.getDestinationLocation());
                m.put("expectedPrice", av.getExpectedPrice());

                m.put("matchType", routeMatch ? "RETURN_LOAD_MATCH" : "PARTIAL_LOAD_MATCH");
                m.put("matchPercentage", routeMatch ? 95 : 75);

                matches.add(m);
            }
        }

        response.put("success", true);
        response.put("loadRequestId", load.getId());
        response.put("pickup", load.getPickupLocation());
        response.put("drop", load.getDropLocation());
        response.put("weight", load.getWeight());
        response.put("matches", matches);

        return response;
    }
    // ================= DRIVERS LIST =================
    public Map<String, Object> getAllDrivers() {
        Map<String, Object> res = new HashMap<>();
        List<Map<String, Object>> list = new ArrayList<>();

        for (Driver d : driverRepository.findAll()) {
            Map<String, Object> m = new HashMap<>();
            m.put("id", d.getId());
            m.put("name", d.getFullName());
            m.put("phone", d.getPhoneNumber());
            m.put("truckNumber", d.getTruckNumber());
            m.put("status", d.getStatus());

            long totalTrips = tripRepository.findByDriverId(d.getId()).size();
            m.put("totalTrips", totalTrips);

            list.add(m);
        }

        res.put("success", true);
        res.put("drivers", list);
        return res;
    }

    // ================= "TRUCKS" LIST (FROM DRIVER) =================
    public Map<String, Object> getAllTrucks() {
        Map<String, Object> res = new HashMap<>();
        List<Map<String, Object>> list = new ArrayList<>();

        for (Driver d : driverRepository.findAll()) {
            Map<String, Object> m = new HashMap<>();
            m.put("truckNumber", d.getTruckNumber());
            m.put("driver", d.getFullName());
            m.put("status", d.getStatus());
            m.put("truckType", d.getTruckType());
            list.add(m);
        }

        res.put("success", true);
        res.put("trucks", list);
        return res;
    }

    // ================= PAYMENTS =================
    public Map<String, Object> getAllPayments() {
        Map<String, Object> res = new HashMap<>();
        List<Map<String, Object>> list = new ArrayList<>();

        for (Payment p : paymentRepository.findAll()) {
            Map<String, Object> m = new HashMap<>();
            m.put("paymentId", p.getPaymentId());
            m.put("amount", p.getAmount());
            m.put("status", p.getPaymentStatus());
            m.put("mode", p.getPaymentMode());
            m.put("time", p.getPaymentTime());
            list.add(m);
        }

        res.put("success", true);
        res.put("payments", list);
        return res;
    }

	public Map<String, Object> getPaymentStatistics() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getTripsAnalytics() {
		// TODO Auto-generated method stub
		return null;
	}

	public Map<String, Object> getAllCustomers() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object updateTruckStatus(Long truckId, String string) {
		// TODO Auto-generated method stub
		return null;
	}

	public Object updateDriverStatus(Long driverId, String string) {
		// TODO Auto-generated method stub
		return null;
	}

	public Map<String, Object> getAvailableTrucks() {
		// TODO Auto-generated method stub
		return null;
	}

	public Map<String, Object> addDriver(Map<String, Object> driverData) {
		// TODO Auto-generated method stub
		return null;
	}

	public Map<String, Object> getActiveDrivers() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object assignDriverAndTruck(Long loadRequestId, Map<String, Object> data) {
		// TODO Auto-generated method stub
		return null;
	}

	public Map<String, Object> getAllLoadRequests() {
		// TODO Auto-generated method stub
		return null;
	}

	public Map<String, Object> addTruck(Map<String, Object> truckData) {
		// TODO Auto-generated method stub
		return null;
	}
	
	public List<PricingConfig> getAllPricingConfigs() {
	    return pricingConfigRepository.findAll();
	}

	public PricingConfig savePricingConfig(PricingConfig config) {
	    return pricingConfigRepository.save(config);
	}

	public PricingConfig updatePricingConfig(Long id, PricingConfig newConfig) {

	    PricingConfig oldConfig = pricingConfigRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Pricing config not found"));

	    oldConfig.setVehicleType(newConfig.getVehicleType());
	    oldConfig.setBaseFare(newConfig.getBaseFare());
	    oldConfig.setRatePerKm(newConfig.getRatePerKm());
	    oldConfig.setRatePerKg(newConfig.getRatePerKg());
	    oldConfig.setFreeWaitingMinutes(newConfig.getFreeWaitingMinutes());
	    oldConfig.setWaitingChargePerHour(newConfig.getWaitingChargePerHour());
	    oldConfig.setReferenceDieselPrice(newConfig.getReferenceDieselPrice());
	    oldConfig.setFuelMultiplier(newConfig.getFuelMultiplier());
	    oldConfig.setBackhaulDiscountPercentage(newConfig.getBackhaulDiscountPercentage());

	    return pricingConfigRepository.save(oldConfig);
	}

	public void deletePricingConfig(Long id) {
	    pricingConfigRepository.deleteById(id);
	}

	public double calculateEstimatedPrice(String vehicleType, double distance, double weight) {

	    PricingConfig config = pricingConfigRepository
	            .findByVehicleTypeIgnoreCase(vehicleType)
	            .orElseThrow(() -> new RuntimeException("Pricing config not found for " + vehicleType));

	    double baseFare = config.getBaseFare();
	    double distanceCost = distance * config.getRatePerKm();
	    double weightCost = weight * config.getRatePerKg();

	    return baseFare + distanceCost + weightCost;
	}
}