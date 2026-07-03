package com.example.truckbooking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.truckbooking.model.Customer;
import com.example.truckbooking.model.LoadRequest;
import com.example.truckbooking.model.Payment;
import com.example.truckbooking.model.Trip;
import com.example.truckbooking.repository.CustomerRepository;
import com.example.truckbooking.repository.LoadRequestRepository;
import com.example.truckbooking.repository.PaymentRepository;
import com.example.truckbooking.repository.TripRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Service
@Transactional
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private LoadRequestRepository loadRequestRepository;

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private AdminService adminService;

    public Map<String, Object> registerCustomer(Customer customer) {
        Map<String, Object> response = new HashMap<>();

        if (customerRepository.existsByPhoneNumber(customer.getPhoneNumber())) {
            response.put("success", false);
            response.put("message", "Phone number already registered");
            return response;
        }

        Customer savedCustomer = customerRepository.save(customer);

        response.put("success", true);
        response.put("message", "Registration successful");
        response.put("customerId", savedCustomer.getId());
        response.put("name", savedCustomer.getName());

        return response;
    }

    public Map<String, Object> loginCustomer(String phoneNumber, String password) {
        Map<String, Object> response = new HashMap<>();

        Customer customer = customerRepository.findByPhoneNumberAndPassword(phoneNumber, password)
                .orElse(null);

        if (customer != null) {
            response.put("success", true);
            response.put("message", "Login successful");
            response.put("customerId", customer.getId());
            response.put("name", customer.getName());
        } else {
            response.put("success", false);
            response.put("message", "Invalid phone number or password");
        }

        return response;
    }

    public Map<String, Object> createLoadRequest(Long customerId, Map<String, Object> loadRequestData) {
        Map<String, Object> response = new HashMap<>();

        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer == null) {
            response.put("success", false);
            response.put("message", "Customer not found");
            return response;
        }

        LoadRequest loadRequest = new LoadRequest();

        String pickupLocation = (String) loadRequestData.get("pickupLocation");
        String dropLocation = (String) loadRequestData.get("dropLocation");
        String loadType = (String) loadRequestData.get("loadType");
        String vehicleType = (String) loadRequestData.get("vehicleType");

        Double weight = Double.valueOf(loadRequestData.get("weight").toString());
        Double distance = Double.valueOf(loadRequestData.get("distance").toString());

        Double estimatedPrice = adminService.calculateEstimatedPrice(
                vehicleType,
                distance,
                weight
        );

        loadRequest.setPickupLocation(pickupLocation);
        loadRequest.setDropLocation(dropLocation);
        loadRequest.setLoadType(loadType);
        loadRequest.setWeight(weight);
        loadRequest.setVehicleType(vehicleType);
        loadRequest.setDistance(distance);
        loadRequest.setEstimatedPrice(estimatedPrice);
        loadRequest.setCustomer(customer);
        loadRequest.setStatus("PENDING");
        loadRequest.setCreatedAt(LocalDateTime.now());

        if (loadRequestData.get("alternativePhone") != null) {
            loadRequest.setAlternativePhone(loadRequestData.get("alternativePhone").toString());
        }

        String requestId = "LR" + (100 + loadRequestRepository.count());
        loadRequest.setRequestId(requestId);

        LoadRequest savedRequest = loadRequestRepository.save(loadRequest);

        response.put("success", true);
        response.put("message", "Load request submitted");
        response.put("requestId", savedRequest.getRequestId());
        response.put("status", "Waiting for Admin Assignment...");
        response.put("loadRequestId", savedRequest.getId());
        response.put("vehicleType", savedRequest.getVehicleType());
        response.put("distance", savedRequest.getDistance());
        response.put("estimatedPrice", savedRequest.getEstimatedPrice());

        return response;
    }

    public Map<String, Object> getTripByLoadRequest(Long loadRequestId) {
        Map<String, Object> response = new HashMap<>();

        Trip trip = tripRepository.findByLoadRequestId(loadRequestId).orElse(null);

        if (trip != null) {
            response.put("success", true);
            response.put("truckNumber", trip.getTruckNumber());
            response.put("driverName", trip.getDriverName());
            response.put("driverPhone", trip.getDriverPhone());
            response.put("tripId", trip.getTripId());
            response.put("status", trip.getTripStatus());
        } else {
            response.put("success", false);
            response.put("message", "No truck assigned yet");
        }

        return response;
    }

    public Map<String, Object> startTrip(Long tripId) {
        Map<String, Object> response = new HashMap<>();

        Trip trip = tripRepository.findById(tripId).orElse(null);
        if (trip == null) {
            response.put("success", false);
            response.put("message", "Trip not found");
            return response;
        }

        trip.setTripStatus("IN_PROGRESS");
        trip.setStartTime(LocalDateTime.now());
        tripRepository.save(trip);

        LoadRequest loadRequest = trip.getLoadRequest();
        if (loadRequest != null) {
            loadRequest.setStatus("IN_PROGRESS");
            loadRequestRepository.save(loadRequest);
        }

        response.put("success", true);
        response.put("message", "Trip started");
        response.put("status", "Trip In Progress");

        return response;
    }

    public Map<String, Object> createPayment(Long tripId, Map<String, Object> paymentData) {
        Map<String, Object> response = new HashMap<>();

        Trip trip = tripRepository.findById(tripId).orElse(null);
        if (trip == null) {
            response.put("success", false);
            response.put("message", "Trip not found");
            return response;
        }

        Payment payment = new Payment();
        payment.setAmount(Double.valueOf(paymentData.get("amount").toString()));
        payment.setPaymentMode((String) paymentData.get("paymentMode"));
        payment.setPaymentStatus((String) paymentData.get("paymentStatus"));
        payment.setTrip(trip);

        String paymentId = "PAY" + (100 + paymentRepository.count());
        payment.setPaymentId(paymentId);

        Payment savedPayment = paymentRepository.save(payment);

        trip.setTripStatus("COMPLETED");
        trip.setEndTime(LocalDateTime.now());
        tripRepository.save(trip);

        LoadRequest loadRequest = trip.getLoadRequest();
        if (loadRequest != null) {
            loadRequest.setStatus("COMPLETED");
            loadRequestRepository.save(loadRequest);
        }

        response.put("success", true);
        response.put("message", "Payment successful");
        response.put("paymentId", savedPayment.getPaymentId());
        response.put("amount", savedPayment.getAmount());
        response.put("status", "Trip Completed");

        return response;
    }

    public Map<String, Object> completeTrip(Long tripId) {
        Map<String, Object> response = new HashMap<>();

        Trip trip = tripRepository.findById(tripId).orElse(null);
        if (trip == null) {
            response.put("success", false);
            response.put("message", "Trip not found");
            return response;
        }

        trip.setTripStatus("COMPLETED");
        trip.setEndTime(LocalDateTime.now());
        tripRepository.save(trip);

        response.put("success", true);
        response.put("message", "Thank you! Your delivery is complete.");

        return response;
    }

    public List<LoadRequest> getCustomerLoadRequests(Long customerId) {
        return loadRequestRepository.findByCustomerId(customerId);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}