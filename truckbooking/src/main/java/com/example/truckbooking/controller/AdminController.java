package com.example.truckbooking.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.truckbooking.model.PricingConfig;
import com.example.truckbooking.service.AdminService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {
    
    @Autowired
    private AdminService adminService;
    
    // Screen 1: Admin Login
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> adminLogin(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");
        
        Map<String, Object> response = adminService.adminLogin(username, password);
        boolean success = (boolean) response.get("success");
        
        if (success) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(401).body(response);
        }
    }
    
    // Screen 2: Dashboard Overview
    @GetMapping("/dashboard/summary")
    public ResponseEntity<Map<String, Object>> getDashboardSummary() {
        Map<String, Object> response = adminService.getDashboardSummary();
        return ResponseEntity.ok(response);
    }
    
    // Screen 3: Pending Load Requests
    @GetMapping("/load-requests/pending")
    public ResponseEntity<Map<String, Object>> getPendingLoadRequests() {
        Map<String, Object> response = adminService.getPendingLoadRequests();
        return ResponseEntity.ok(response);
    }
    
    // Get all load requests
    @GetMapping("/load-requests/all")
    public ResponseEntity<Map<String, Object>> getAllLoadRequests() {
        Map<String, Object> response = adminService.getAllLoadRequests();
        return ResponseEntity.ok(response);
    }
    
    // Screen 4: Assign Driver + Truck
//    @PostMapping("/assign/{loadRequestId}")
//    public ResponseEntity<Map<String, Object>> assignDriverAndTruck(
//            @PathVariable Long loadRequestId,
//            @RequestBody Map<String, Object> assignmentData) {
//        
//        Map<String, Object> response = adminService.assignDriverAndTruck(loadRequestId, assignmentData);
//        boolean success = (boolean) response.get("success");
//        
//        if (success) {
//            return ResponseEntity.ok(response);
//        } else {
//            return ResponseEntity.badRequest().body(response);
//        }
//    }
    @GetMapping("/load-matching/{loadRequestId}")
    public ResponseEntity<Map<String, Object>> matchDriversForLoad(
            @PathVariable Long loadRequestId) {

        return ResponseEntity.ok(adminService.matchDriversForLoad(loadRequestId));
    }

    @PostMapping("/assign-driver")
    public ResponseEntity<Map<String, Object>> assignDriver(
            @RequestParam Long loadRequestId,
            @RequestParam Long driverId) {

        return ResponseEntity.ok(adminService.assignDriver(loadRequestId, driverId));
    }

    
    // Screen 5: Drivers List
    @GetMapping("/drivers")
    public ResponseEntity<Map<String, Object>> getAllDrivers() {
        Map<String, Object> response = adminService.getAllDrivers();
        return ResponseEntity.ok(response);
    }
    
    // Get active drivers
    @GetMapping("/drivers/active")
    public ResponseEntity<Map<String, Object>> getActiveDrivers() {
        Map<String, Object> response = adminService.getActiveDrivers();
        return ResponseEntity.ok(response);
    }
    
    // Screen 6: Trucks List
    @GetMapping("/trucks")
    public ResponseEntity<Map<String, Object>> getAllTrucks() {
        Map<String, Object> response = adminService.getAllTrucks();
        return ResponseEntity.ok(response);
    }
    
    // Get available trucks
    @GetMapping("/trucks/available")
    public ResponseEntity<Map<String, Object>> getAvailableTrucks() {
        Map<String, Object> response = adminService.getAvailableTrucks();
        return ResponseEntity.ok(response);
    }
    
    // Screen 7: Customer List
    @GetMapping("/customers")
    public ResponseEntity<Map<String, Object>> getAllCustomers() {
        Map<String, Object> response = adminService.getAllCustomers();
        return ResponseEntity.ok(response);
    }
    
    // Screen 8: Payments
    @GetMapping("/payments")
    public ResponseEntity<Map<String, Object>> getAllPayments() {
        Map<String, Object> response = adminService.getAllPayments();
        return ResponseEntity.ok(response);
    }
    
    // Get payment statistics
    @GetMapping("/payments/stats")
    public ResponseEntity<Map<String, Object>> getPaymentStatistics() {
        Map<String, Object> response = adminService.getPaymentStatistics();
        return ResponseEntity.ok(response);
    }
    
    // Add new driver
    @PostMapping("/drivers/add")
    public ResponseEntity<Map<String, Object>> addDriver(@RequestBody Map<String, Object> driverData) {
        Map<String, Object> response = adminService.addDriver(driverData);
        boolean success = (boolean) response.get("success");
        
        if (success) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Add new truck
    @PostMapping("/trucks/add")
    public ResponseEntity<Map<String, Object>> addTruck(@RequestBody Map<String, Object> truckData) {
        Map<String, Object> response = adminService.addTruck(truckData);
        boolean success = (boolean) response.get("success");
        
        if (success) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Update driver status
    @PutMapping("/drivers/{driverId}/status")
    public ResponseEntity<Map<String, Object>> updateDriverStatus(
            @PathVariable Long driverId,
            @RequestBody Map<String, String> statusData) {
        
        // This would typically call a service method to update driver status
        Map<String, Object> response = new java.util.HashMap<>();
        response.put("success", true);
        response.put("message", "Driver status updated successfully");
        response.put("driverId", driverId);
        response.put("newStatus", statusData.get("status"));
        
        return ResponseEntity.ok(response);
    }
    
    // Update truck status
    @PutMapping("/trucks/{truckId}/status")
    public ResponseEntity<Map<String, Object>> updateTruckStatus(
            @PathVariable Long truckId,
            @RequestBody Map<String, String> statusData) {
        
        Map<String, Object> response = new java.util.HashMap<>();
        response.put("success", true);
        response.put("message", "Truck status updated successfully");
        response.put("truckId", truckId);
        response.put("newStatus", statusData.get("status"));
        
        return ResponseEntity.ok(response);
    }
    
    // Get trips analytics
    @GetMapping("/analytics/trips")
    public ResponseEntity<Map<String, Object>> getTripsAnalytics() {
        Map<String, Object> response = new java.util.HashMap<>();
        
        // Mock data for analytics
        response.put("totalTrips", 150);
        response.put("completedTrips", 142);
        response.put("ongoingTrips", 5);
        response.put("cancelledTrips", 3);
        response.put("avgDeliveryTime", "4.5 hours");
        response.put("revenueThisMonth", 1250000.0);
        response.put("mostActiveDriver", "Kumar (45 trips)");
        response.put("mostCommonRoute", "Harur → Koyambedu");
        response.put("success", true);
        
        return ResponseEntity.ok(response);
  }
     

        

  //Pricing     
    @GetMapping("/pricing/configs")
    public List<PricingConfig> getAllPricingConfigs() {
        return adminService.getAllPricingConfigs();
    }

    @PostMapping("/pricing/config")
    public PricingConfig savePricingConfig(@RequestBody PricingConfig config) {
        return adminService.savePricingConfig(config);
    }

    @PutMapping("/pricing/config/{id}")
    public PricingConfig updatePricingConfig(
            @PathVariable Long id,
            @RequestBody PricingConfig config) {
        return adminService.updatePricingConfig(id, config);
    }

    @DeleteMapping("/pricing/config/{id}")
    public String deletePricingConfig(@PathVariable Long id) {
        adminService.deletePricingConfig(id);
        return "Pricing config deleted successfully";
    }

}

