package com.example.truckbooking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "trucks")
public class Truck {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "truck_number", nullable = false, unique = true)
    private String truckNumber;

    @Column(name = "truck_type", nullable = false)
    private String truckType; // OPEN_BODY, CONTAINER

    @Column(nullable = false)
    private String status = "AVAILABLE"; // AVAILABLE, ON_TRIP, MAINTENANCE

    @Column(name = "driver_assigned")
    private Long driverAssigned; // Driver ID (FK reference)

    @Column(name = "capacity")
    private String capacity;

    @Column(name = "model")
    private String model;

    @Column(name = "registration")
    private String registration;

    @Column(name = "insurance_number")
    private String insuranceNumber;

    @Column(name = "insurance_expiry")
    private String insuranceExpiry;

    // ---------------- CONSTRUCTORS ----------------

    public Truck() {
    }

    public Truck(String truckNumber, String truckType, String capacity, String model) {
        this.truckNumber = truckNumber;
        this.truckType = truckType;
        this.capacity = capacity;
        this.model = model;
    }

    // ---------------- GETTERS & SETTERS ----------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTruckNumber() {
        return truckNumber;
    }

    public void setTruckNumber(String truckNumber) {
        this.truckNumber = truckNumber;
    }

    public String getTruckType() {
        return truckType;
    }

    public void setTruckType(String truckType) {
        this.truckType = truckType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getDriverAssigned() {
        return driverAssigned;
    }

    public void setDriverAssigned(Long long1) {
        this.driverAssigned = long1;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getRegistration() {
        return registration;
    }

    public void setRegistration(String registration) {
        this.registration = registration;
    }

    public String getInsuranceNumber() {
        return insuranceNumber;
    }

    public void setInsuranceNumber(String insuranceNumber) {
        this.insuranceNumber = insuranceNumber;
    }

    public String getInsuranceExpiry() {
        return insuranceExpiry;
    }

    public void setInsuranceExpiry(String insuranceExpiry) {
        this.insuranceExpiry = insuranceExpiry;
    }

	public void setDriverAssigned(String fullName) {
		// TODO Auto-generated method stub
		
	}
}
