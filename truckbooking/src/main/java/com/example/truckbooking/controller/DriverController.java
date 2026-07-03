package com.example.truckbooking.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.truckbooking.service.DriverService;
import java.util.Map;

@RestController
@RequestMapping("/api/driver")
@CrossOrigin(origins = "*")
public class DriverController {
    
    @Autowired
    private DriverService driverService;
    
    // Screen 1: Driver Registration
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> registerDriver(@RequestBody Map<String, Object> driverData) {
        Map<String, Object> response = driverService.registerDriver(driverData);
        boolean success = (boolean) response.get("success");
        
        if (success) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Screen 2: Driver Login
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> loginDriver(@RequestBody Map<String, String> credentials) {
        String phoneNumber = credentials.get("phoneNumber");
        String password = credentials.get("password");
        
        Map<String, Object> response = driverService.loginDriver(phoneNumber, password);
        boolean success = (boolean) response.get("success");
        
        if (success) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(401).body(response);
        }
    }
    
    // Screen 3: Get Assigned Trips
    @GetMapping("/{driverId}/assigned-trips")
    public ResponseEntity<Map<String, Object>> getAssignedTrips(@PathVariable Long driverId) {
        Map<String, Object> response = driverService.getAssignedTrips(driverId);
        return ResponseEntity.ok(response);
    }
    @PostMapping("/{driverId}/return-load")
    public ResponseEntity<Map<String, Object>> createReturnLoad(
            @PathVariable Long driverId,
            @RequestBody Map<String, Object> data) {

        Map<String, Object> response = driverService.createReturnLoad(driverId, data);

        if ((boolean) response.get("success")) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.badRequest().body(response);
    }

    @PostMapping("/{driverId}/partial-load")
    public ResponseEntity<Map<String, Object>> createPartialLoad(
            @PathVariable Long driverId,
            @RequestBody Map<String, Object> data) {

        Map<String, Object> response = driverService.createPartialLoad(driverId, data);

        if ((boolean) response.get("success")) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.badRequest().body(response);
    }

    @GetMapping("/{driverId}/availability")
    public ResponseEntity<Map<String, Object>> getDriverAvailability(
            @PathVariable Long driverId) {

        Map<String, Object> response = driverService.getDriverAvailability(driverId);
        return ResponseEntity.ok(response);
    }
    
  
// // Screen 4: View Trip Details
//    @GetMapping("/trip/{tripId}")
//    public ResponseEntity<Map<String, Object>> getTripDetails(
//            @PathVariable String tripId) {
//
//        Map<String, Object> response = driverService.getTripDetails(tripId);
//
//        return ResponseEntity.ok(response);
//    }

    @GetMapping("/trip/{tripId}")
    public ResponseEntity<Map<String, Object>> getTripDetail(@PathVariable String tripId) {
        Map<String, Object> response = driverService.getTripDetails(tripId);
        return ResponseEntity.ok(response);
    }


    // Screen 5: Mark Pickup Location Reached
    @PutMapping("/trip/{tripId}/pickup-reached")
    public ResponseEntity<Map<String, Object>> markPickupReached(@PathVariable Long tripId) {
        Map<String, Object> response = driverService.markPickupReached(tripId);
        boolean success = (boolean) response.get("success");
        
        if (success) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Screen 6: Start Trip
    @PutMapping("/trip/{tripId}/start")
    public ResponseEntity<Map<String, Object>> startTrip(@PathVariable Long tripId) {
        Map<String, Object> response = driverService.startTrip(tripId);
        boolean success = (boolean) response.get("success");
        
        if (success) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Screen 7: Mark as Delivered
    @PutMapping("/trip/{tripId}/deliver")
    public ResponseEntity<Map<String, Object>> markAsDelivered(@PathVariable Long tripId) {
        Map<String, Object> response = driverService.markAsDelivered(tripId);
        boolean success = (boolean) response.get("success");
        
        if (success) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Screen 8: Trip Completed
    @PutMapping("/trip/{tripId}/complete")
    public ResponseEntity<Map<String, Object>> completeTrip(@PathVariable Long tripId) {
        Map<String, Object> response = driverService.completeTrip(tripId);
        boolean success = (boolean) response.get("success");
        
        if (success) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Get Driver Profile
    @GetMapping("/{driverId}/profile")
    public ResponseEntity<Map<String, Object>> getDriverProfile(@PathVariable Long driverId) {
        Map<String, Object> response = driverService.getDriverProfile(driverId);
        boolean success = (boolean) response.get("success");
        
        if (success) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
}

