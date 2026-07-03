package com.example.truckbooking.model;


import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "driver_availability")
public class DriverAvailability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long driverId;
    private String driverName;
    private String phoneNumber;
    private String truckNumber;

    private String availabilityType; // RETURN_LOAD / PARTIAL_LOAD

    private String currentLocation;
    private String destinationLocation;
    private String routeDetails;

    private String truckType;
    private Double truckCapacity;
    private Double availableCapacity;
    private Double availableWeight;

    private String preferredLoadType;
    private Double expectedPrice;

    private LocalDate availableDate;
    private LocalTime availableTime;

    private String notes;
    private String status = "AVAILABLE";

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }

    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getTruckNumber() { return truckNumber; }
    public void setTruckNumber(String truckNumber) { this.truckNumber = truckNumber; }

    public String getAvailabilityType() { return availabilityType; }
    public void setAvailabilityType(String availabilityType) { this.availabilityType = availabilityType; }

    public String getCurrentLocation() { return currentLocation; }
    public void setCurrentLocation(String currentLocation) { this.currentLocation = currentLocation; }

    public String getDestinationLocation() { return destinationLocation; }
    public void setDestinationLocation(String destinationLocation) { this.destinationLocation = destinationLocation; }

    public String getRouteDetails() { return routeDetails; }
    public void setRouteDetails(String routeDetails) { this.routeDetails = routeDetails; }

    public String getTruckType() { return truckType; }
    public void setTruckType(String truckType) { this.truckType = truckType; }

    public Double getTruckCapacity() { return truckCapacity; }
    public void setTruckCapacity(Double truckCapacity) { this.truckCapacity = truckCapacity; }

    public Double getAvailableCapacity() { return availableCapacity; }
    public void setAvailableCapacity(Double availableCapacity) { this.availableCapacity = availableCapacity; }

    public Double getAvailableWeight() { return availableWeight; }
    public void setAvailableWeight(Double availableWeight) { this.availableWeight = availableWeight; }

    public String getPreferredLoadType() { return preferredLoadType; }
    public void setPreferredLoadType(String preferredLoadType) { this.preferredLoadType = preferredLoadType; }

    public Double getExpectedPrice() { return expectedPrice; }
    public void setExpectedPrice(Double expectedPrice) { this.expectedPrice = expectedPrice; }

    public LocalDate getAvailableDate() { return availableDate; }
    public void setAvailableDate(LocalDate availableDate) { this.availableDate = availableDate; }

    public LocalTime getAvailableTime() { return availableTime; }
    public void setAvailableTime(LocalTime availableTime) { this.availableTime = availableTime; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
