package com.example.truckbooking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.truckbooking.model.Customer;
import com.example.truckbooking.model.LoadRequest;
import com.example.truckbooking.service.CustomerService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customer")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Customer Register
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> registerCustomer(
            @RequestBody Customer customer) {

        Map<String, Object> response = customerService.registerCustomer(customer);

        if ((boolean) response.get("success")) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.badRequest().body(response);
    }

    // Customer Login
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> loginCustomer(
            @RequestBody Map<String, String> credentials) {

        String phoneNumber = credentials.get("phoneNumber");
        String password = credentials.get("password");

        Map<String, Object> response =
                customerService.loginCustomer(phoneNumber, password);

        if ((boolean) response.get("success")) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(401).body(response);
    }

    // Create Load Request with estimated price
    @PostMapping("/{customerId}/load-request")
    public ResponseEntity<Map<String, Object>> createLoadRequest(
            @PathVariable Long customerId,
            @RequestBody Map<String, Object> loadRequestData) {

        Map<String, Object> response =
                customerService.createLoadRequest(customerId, loadRequestData);

        if ((boolean) response.get("success")) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.badRequest().body(response);
    }

    // Get My Load Requests
    @GetMapping("/{customerId}/load-requests")
    public ResponseEntity<List<LoadRequest>> getCustomerLoadRequests(
            @PathVariable Long customerId) {

        List<LoadRequest> loadRequests =
                customerService.getCustomerLoadRequests(customerId);

        return ResponseEntity.ok(loadRequests);
    }

    // Assigned Driver / Trip Details
    @GetMapping("/load-request/{loadRequestId}/trip")
    public ResponseEntity<Map<String, Object>> getTripByLoadRequest(
            @PathVariable Long loadRequestId) {

        Map<String, Object> response =
                customerService.getTripByLoadRequest(loadRequestId);

        if ((boolean) response.get("success")) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.ok(response);
    }

    // Start Trip
    @PutMapping("/trip/{tripId}/start")
    public ResponseEntity<Map<String, Object>> startTrip(
            @PathVariable Long tripId) {

        Map<String, Object> response = customerService.startTrip(tripId);

        if ((boolean) response.get("success")) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.badRequest().body(response);
    }

    // Make Payment
    @PostMapping("/trip/{tripId}/payment")
    public ResponseEntity<Map<String, Object>> makePayment(
            @PathVariable Long tripId,
            @RequestBody Map<String, Object> paymentData) {

        Map<String, Object> response =
                customerService.createPayment(tripId, paymentData);

        if ((boolean) response.get("success")) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.badRequest().body(response);
    }

    // Complete Trip
    @PutMapping("/trip/{tripId}/complete")
    public ResponseEntity<Map<String, Object>> completeTrip(
            @PathVariable Long tripId) {

        Map<String, Object> response =
                customerService.completeTrip(tripId);

        if ((boolean) response.get("success")) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.badRequest().body(response);
    }

    // Admin / React use
    @GetMapping("/all")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }
}