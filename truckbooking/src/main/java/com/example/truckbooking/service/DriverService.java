package com.example.truckbooking.service;

import org.springframework.beans.factory.annotation.Autowired;
import com.example.truckbooking.model.DriverAvailability;
import com.example.truckbooking.repository.DriverAvailabilityRepository;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.truckbooking.model.Driver;
import com.example.truckbooking.model.LoadRequest;
import com.example.truckbooking.model.Trip;
import com.example.truckbooking.model.Truck;
import com.example.truckbooking.repository.DriverRepository;
import com.example.truckbooking.repository.LoadRequestRepository;
import com.example.truckbooking.repository.TripRepository;
import com.example.truckbooking.repository.TruckRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
public class DriverService {
    
    @Autowired
    private DriverRepository driverRepository;
    
    @Autowired
    private TripRepository tripRepository;
    
    @Autowired
    private LoadRequestRepository loadRequestRepository;
    
    @Autowired
    private TruckRepository truckRepository;
    
    @Autowired
    private DriverAvailabilityRepository driverAvailabilityRepository;
    // Screen 1: Driver Registration
    public Map<String, Object> registerDriver(Map<String, Object> driverData) {
        Map<String, Object> response = new HashMap<>();
        
        // Check if phone number already exists
        if (driverRepository.existsByPhoneNumber((String) driverData.get("phoneNumber"))) {
            response.put("success", false);
            response.put("message", "Phone number already registered");
            return response;
        }
        
        // Check if license number already exists
        if (driverRepository.existsByLicenseNumber((String) driverData.get("licenseNumber"))) {
            response.put("success", false);
            response.put("message", "License number already registered");
            return response;
        }
        
        // Check if truck exists
        Truck truck = truckRepository.findByTruckNumber((String) driverData.get("truckNumber"))
                .orElse(null);
        if (truck == null) {
            response.put("success", false);
            response.put("message", "Truck number not found in system");
            return response;
        }
        
        // Create driver
        Driver driver = new Driver();
        driver.setFullName((String) driverData.get("fullName"));
        driver.setPhoneNumber((String) driverData.get("phoneNumber"));
        driver.setPassword((String) driverData.get("password"));
        driver.setLicenseNumber((String) driverData.get("licenseNumber"));
        driver.setTruckNumber((String) driverData.get("truckNumber"));
        driver.setStatus("ACTIVE");
        
        Driver savedDriver = driverRepository.save(driver);
        
        // Update truck with driver assignment
        truck.setDriverAssigned(savedDriver.getFullName());
        truckRepository.save(truck);
        
        response.put("success", true);
        response.put("message", "Driver registration successful");
        response.put("driverId", savedDriver.getId());
        response.put("driverName", savedDriver.getFullName());
        response.put("truckNumber", savedDriver.getTruckNumber());
        
        return response;
    }
    
    // Screen 2: Driver Login
    public Map<String, Object> loginDriver(String phoneNumber, String password) {
        Map<String, Object> response = new HashMap<>();
        
        Driver driver = driverRepository.findByPhoneNumberAndPassword(phoneNumber, password)
                .orElse(null);
        
        if (driver != null) {
            response.put("success", true);
            response.put("message", "Login successful");
            response.put("driverId", driver.getId());
            response.put("driverName", driver.getFullName());
            response.put("truckNumber", driver.getTruckNumber());
            response.put("status", driver.getStatus());
        } else {
            response.put("success", false);
            response.put("message", "Invalid phone number or password");
        }
        
        return response;
    }
    
    // Screen 3: Get Assigned Trips
    public Map<String, Object> getAssignedTrips(Long driverId) {
        Map<String, Object> response = new HashMap<>();
        
        Driver driver = driverRepository.findById(driverId).orElse(null);
        if (driver == null) {
            response.put("success", false);
            response.put("message", "Driver not found");
            return response;
        }
        
        List<Trip> trips = tripRepository.findByDriverId(driverId);
        List<Map<String, Object>> tripList = new ArrayList<>();
        
        for (Trip trip : trips) {
            if (trip.getLoadRequest() != null) {
                Map<String, Object> tripMap = new HashMap<>();
                tripMap.put("tripId", trip.getTripId());
                tripMap.put("pickup", trip.getPickupLocation() != null ? trip.getPickupLocation() : 
                    (trip.getLoadRequest() != null ? trip.getLoadRequest().getPickupLocation() : ""));
                tripMap.put("drop", trip.getDropLocation() != null ? trip.getDropLocation() : 
                    (trip.getLoadRequest() != null ? trip.getLoadRequest().getDropLocation() : ""));
                tripMap.put("loadType", trip.getLoadType() != null ? trip.getLoadType() : 
                    (trip.getLoadRequest() != null ? trip.getLoadRequest().getLoadType() : ""));
                tripMap.put("weight", trip.getWeight() != null ? trip.getWeight() : 
                    (trip.getLoadRequest() != null ? trip.getLoadRequest().getWeight() : 0.0));
                tripMap.put("pickupTime", trip.getPickupTime() != null ? trip.getPickupTime() : "10:30 AM");
                tripMap.put("status", trip.getTripStatus());
                tripMap.put("tripEntityId", trip.getId());
                
                tripList.add(tripMap);
            }
        }
        
        response.put("success", true);
        response.put("trips", tripList);
        
        return response;
    }
    
    public Map<String, Object> createReturnLoad(Long driverId, Map<String, Object> data) {
        Map<String, Object> response = new HashMap<>();

        Driver driver = driverRepository.findById(driverId).orElse(null);
        if (driver == null) {
            response.put("success", false);
            response.put("message", "Driver not found");
            return response;
        }

        DriverAvailability availability = new DriverAvailability();

        availability.setDriverId(driver.getId());
        availability.setDriverName(driver.getFullName());
        availability.setPhoneNumber(driver.getPhoneNumber());
        availability.setTruckNumber(driver.getTruckNumber());
        availability.setAvailabilityType("RETURN_LOAD");

        availability.setCurrentLocation((String) data.get("currentLocation"));
        availability.setDestinationLocation((String) data.get("destinationLocation"));
        availability.setRouteDetails((String) data.get("routeDetails"));
        availability.setTruckType((String) data.get("truckType"));
        availability.setTruckCapacity(Double.valueOf(data.get("truckCapacity").toString()));
        availability.setAvailableCapacity(Double.valueOf(data.get("availableCapacity").toString()));
        availability.setPreferredLoadType((String) data.get("preferredLoadType"));
        availability.setExpectedPrice(Double.valueOf(data.get("expectedPrice").toString()));

        availability.setAvailableDate(LocalDate.parse(data.get("availableDate").toString()));
        availability.setAvailableTime(LocalTime.parse(data.get("availableTime").toString()));

        availability.setNotes((String) data.get("notes"));
        availability.setStatus("AVAILABLE");

        DriverAvailability saved = driverAvailabilityRepository.save(availability);

        response.put("success", true);
        response.put("message", "Return load availability posted successfully");
        response.put("availabilityId", saved.getId());
        response.put("type", saved.getAvailabilityType());

        return response;
    }

    public Map<String, Object> createPartialLoad(Long driverId, Map<String, Object> data) {
        Map<String, Object> response = new HashMap<>();

        Driver driver = driverRepository.findById(driverId).orElse(null);
        if (driver == null) {
            response.put("success", false);
            response.put("message", "Driver not found");
            return response;
        }

        DriverAvailability availability = new DriverAvailability();

        availability.setDriverId(driver.getId());
        availability.setDriverName(driver.getFullName());
        availability.setPhoneNumber(driver.getPhoneNumber());
        availability.setTruckNumber(driver.getTruckNumber());
        availability.setAvailabilityType("PARTIAL_LOAD");

        availability.setCurrentLocation((String) data.get("currentLocation"));
        availability.setDestinationLocation((String) data.get("destinationLocation"));
        availability.setRouteDetails((String) data.get("routeDetails"));
        availability.setTruckType((String) data.get("truckType"));
        availability.setTruckCapacity(Double.valueOf(data.get("truckCapacity").toString()));
        availability.setAvailableCapacity(Double.valueOf(data.get("availableCapacity").toString()));
        availability.setAvailableWeight(Double.valueOf(data.get("availableWeight").toString()));
        availability.setPreferredLoadType((String) data.get("preferredLoadType"));
        availability.setExpectedPrice(Double.valueOf(data.get("expectedPrice").toString()));

        availability.setAvailableDate(LocalDate.parse(data.get("availableDate").toString()));
        availability.setAvailableTime(LocalTime.parse(data.get("availableTime").toString()));

        availability.setNotes((String) data.get("notes"));
        availability.setStatus("AVAILABLE");

        DriverAvailability saved = driverAvailabilityRepository.save(availability);

        response.put("success", true);
        response.put("message", "Partial load availability posted successfully");
        response.put("availabilityId", saved.getId());
        response.put("type", saved.getAvailabilityType());

        return response;
    }

    public Map<String, Object> getDriverAvailability(Long driverId) {
        Map<String, Object> response = new HashMap<>();

        List<DriverAvailability> list = driverAvailabilityRepository.findByDriverId(driverId);

        response.put("success", true);
        response.put("availability", list);

        return response;
    }
    
    // Screen 4: View Trip Details
//    public Map<String, Object> getTripDetails(String tripId) {
//        Map<String, Object> response = new HashMap<>();
//        
//        Trip trip = tripRepository.findByTripId(tripId);
//
//        if (trip == null) {
//            response.put("success", false);
//            response.put("message", "Trip not found");
//            return response;
//        }
//        
//        LoadRequest loadRequest = trip.getLoadRequest();
//        
//        response.put("success", true);
//        response.put("tripId", trip.getTripId());
//        response.put("pickup", trip.getPickupLocation() != null ? trip.getPickupLocation() : 
//            (loadRequest != null ? loadRequest.getPickupLocation() : ""));
//        response.put("drop", trip.getDropLocation() != null ? trip.getDropLocation() : 
//            (loadRequest != null ? loadRequest.getDropLocation() : ""));
//        response.put("loadType", trip.getLoadType() != null ? trip.getLoadType() : 
//            (loadRequest != null ? loadRequest.getLoadType() : ""));
//        response.put("weight", trip.getWeight() != null ? trip.getWeight() : 
//            (loadRequest != null ? loadRequest.getWeight() : 0.0));
//        response.put("pickupTime", trip.getPickupTime() != null ? trip.getPickupTime() : "10:30 AM");
//        response.put("status", trip.getTripStatus());
//        response.put("truckNumber", trip.getTruckNumber());
//        response.put("driverName", trip.getDriverName());
//        response.put("driverPhone", trip.getDriverPhone());
//        
//        return response;
//    }
//  //Screen 4: View Trip Details
//    public Map<String, Object> getTripDetails(String tripId) {
//
//        Map<String, Object> response = new HashMap<>();
//
//        Optional<Trip> trip = tripRepository.findByTripId(tripId);
//      
//        if (trip == null) {
//            response.put("success", false);
//            response.put("message", "Trip not found");
//            return response;
//        }
//
//        response.put("success", true);
//        response.put("data", trip);
//        return response;
//    }
    @Transactional
    public Map<String, Object> getTripDetails(String tripId) {

        Map<String, Object> response = new HashMap<>();

        Optional<Trip> optionalTrip = tripRepository.findByTripId(tripId);

        if (optionalTrip.isEmpty()) {
            response.put("success", false);
            response.put("message", "Trip not found");
            return response;
        }

        Trip trip = optionalTrip.get();

        Map<String, Object> data = new HashMap<>();
        data.put("tripId", trip.getTripId());
        data.put("tripStatus", trip.getTripStatus());
        data.put("truckNumber", trip.getTruckNumber());
        data.put("startTime", trip.getStartTime());
        data.put("endTime", trip.getEndTime());

        // SAFE – use stored columns
        data.put("driverName", trip.getDriverName());
        data.put("driverPhone", trip.getDriverPhone());

        // SAFE – LAZY handled by @Transactional
        if (trip.getLoadRequest() != null) {
            data.put("pickupLocation", trip.getLoadRequest().getPickupLocation());
            data.put("dropLocation", trip.getLoadRequest().getDropLocation());
            data.put("loadType", trip.getLoadRequest().getLoadType());
        }

        response.put("success", true);
        response.put("data", data);
        return response;
    }


    
 
    // Screen 5: Mark Pickup Location Reached
    public Map<String, Object> markPickupReached(Long tripId) {
        Map<String, Object> response = new HashMap<>();
        
        Trip trip = tripRepository.findById(tripId).orElse(null);
        if (trip == null) {
            response.put("success", false);
            response.put("message", "Trip not found");
            return response;
        }
        
        trip.setTripStatus("PICKUP_REACHED");
        tripRepository.save(trip);
        
        response.put("success", true);
        response.put("message", "Pickup location reached");
        response.put("status", "Goods ready for loading");
        
        return response;
    }
    
    // Screen 6: Start Trip
    public Map<String, Object> startTrip(Long tripId) {
        Map<String, Object> response = new HashMap<>();
        
        Trip trip = tripRepository.findById(tripId).orElse(null);
        if (trip == null) {
            response.put("success", false);
            response.put("message", "Trip not found");
            return response;
        }
        
        // Update trip status
        trip.setTripStatus("IN_PROGRESS");
        trip.setStartTime(LocalDateTime.now());
        tripRepository.save(trip);
        
        // Update driver status
        Driver driver = trip.getDriver();
        if (driver != null) {
            driver.setStatus("ON_TRIP");
            driverRepository.save(driver);
        }
        
        // Update truck status
        Truck truck = truckRepository.findByTruckNumber(trip.getTruckNumber()).orElse(null);
        if (truck != null) {
            truck.setStatus("ON_TRIP");
            truckRepository.save(truck);
        }
        
        // Update load request status
        LoadRequest loadRequest = trip.getLoadRequest();
        if (loadRequest != null) {
            loadRequest.setStatus("IN_PROGRESS");
            loadRequestRepository.save(loadRequest);
        }
        
        response.put("success", true);
        response.put("message", "Trip started successfully");
        response.put("status", "Driving to drop location...");
        
        return response;
    }
    
    // Screen 7: Mark as Delivered
    public Map<String, Object> markAsDelivered(Long tripId) {
        Map<String, Object> response = new HashMap<>();
        
        Trip trip = tripRepository.findById(tripId).orElse(null);
        if (trip == null) {
            response.put("success", false);
            response.put("message", "Trip not found");
            return response;
        }
        
        trip.setTripStatus("DELIVERED");
        tripRepository.save(trip);
        
        // Update load request status
        LoadRequest loadRequest = trip.getLoadRequest();
        if (loadRequest != null) {
            loadRequest.setStatus("DELIVERED");
            loadRequestRepository.save(loadRequest);
        }
        
        response.put("success", true);
        response.put("message", "Goods delivered successfully!");
        response.put("status", "Delivery completed");
        
        return response;
    }
    
    // Screen 8: Trip Completed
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
        
        // Update driver status
        Driver driver = trip.getDriver();
        if (driver != null) {
            driver.setStatus("ACTIVE");
            driverRepository.save(driver);
        }
        
        // Update truck status
        Truck truck = truckRepository.findByTruckNumber(trip.getTruckNumber()).orElse(null);
        if (truck != null) {
            truck.setStatus("AVAILABLE");
//            truck.setDriverAssigned(null);
            truckRepository.save(truck);
        }
        
        // Update load request status
        LoadRequest loadRequest = trip.getLoadRequest();
        if (loadRequest != null) {
            loadRequest.setStatus("COMPLETED");
            loadRequestRepository.save(loadRequest);
        }
        
        response.put("success", true);
        response.put("message", "Trip completed successfully");
        response.put("status", "Back to Dashboard");
        
        return response;
    }
    
    // Get driver profile
    public Map<String, Object> getDriverProfile(Long driverId) {
        Map<String, Object> response = new HashMap<>();
        
        Driver driver = driverRepository.findById(driverId).orElse(null);
        if (driver == null) {
            response.put("success", false);
            response.put("message", "Driver not found");
            return response;
        }
        
        response.put("success", true);
        response.put("driverId", driver.getId());
        response.put("fullName", driver.getFullName());
        response.put("phoneNumber", driver.getPhoneNumber());
        response.put("licenseNumber", driver.getLicenseNumber());
        response.put("truckNumber", driver.getTruckNumber());
        response.put("status", driver.getStatus());
        
        // Get total trips completed
        List<Trip> trips = tripRepository.findByDriverId(driverId);
        long completedTrips = trips.stream()
                .filter(t -> "COMPLETED".equals(t.getTripStatus()))
                .count();
        
        response.put("totalTrips", trips.size());
        response.put("completedTrips", completedTrips);
        
        return response;
    }

	public Driver registerDriver(Driver driver) {
		// TODO Auto-generated method stub
		return null;
	}

	public Driver updateDriver(Long id, Driver driverDetails) {
		// TODO Auto-generated method stub
		return null;
	}

	public void deleteDriver(Long id) {
		// TODO Auto-generated method stub
		
	}

	public Optional<Driver> authenticate(String licenseNumber, String password) {
		// TODO Auto-generated method stub
		return null;
	}

	public Optional<Driver> getDriverByLicense(String licenseNumber) {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getAllDrivers() {
		// TODO Auto-generated method stub
		return null;
	}

	public Optional<Driver> getDriverById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}
}

