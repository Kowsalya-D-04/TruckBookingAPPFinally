package com.example.truckbooking.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "drivers")
public class Driver {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
  

    @Column(name = "full_name", nullable = false)
    private String fullName;
    
    @Column(name = "license_number", unique = true, nullable = false)
    private String licenseNumber;
    
    @Column(name = "password", nullable = false)
    private String password;
    
    @Column(name = "phone_number", unique = true, nullable = false)
    private String phoneNumber;
    
    @Column(name = "email", unique = true)
    private String email;
    
    @Column(name = "truck_number")
    private String truckNumber;
    
    @Column(name = "status")
    private String status = "ACTIVE";
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    // Constructors
    public Driver() {}
    
    public Driver(String fullName, String licenseNumber, String password, 
                  String phoneNumber, String truckNumber) {
        this.fullName = fullName;
        this.licenseNumber = licenseNumber;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.truckNumber = truckNumber;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getTruckNumber() { return truckNumber; }
    public void setTruckNumber(String truckNumber) { this.truckNumber = truckNumber; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
  

	public void setName(String string) {
		// TODO Auto-generated method stub
		
	}

	public void setTruckType(String truckType) {
		// TODO Auto-generated method stub
		
	}

	public void setTruckCapacity(String truckCapacity) {
		// TODO Auto-generated method stub
		
	}

	public void setTruckModel(String truckModel) {
		// TODO Auto-generated method stub
		
	}

	public void setTruckImages(String saveFiles) {
		// TODO Auto-generated method stub
		
	}

	public void setDriverDocuments(String saveFiles) {
		// TODO Auto-generated method stub
		
	}

	public Object getTruckType() {
		// TODO Auto-generated method stub
		return null;
	}
}
//package com.example.truckbooking.model;
//
//import jakarta.persistence.*;
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "drivers")
//public class Driver {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    // BASIC DETAILS
//    @Column(nullable = false)
//    private String fullName;
//
//    @Column(nullable = false, unique = true)
//    private String phoneNumber;
//
//    private String email;
//
//    @Column(nullable = false)
//    private String password;
//
//    @Column(nullable = false, unique = true)
//    private String licenseNumber;
//
//    private String status = "ACTIVE"; // ACTIVE, ON_TRIP, BLOCKED
//
//    // TRUCK DETAILS
//    @Column(nullable = false, unique = true)
//    private String truckNumber;
//
//    private String truckType;
//    private String truckCapacity;
//    private String truckModel;
//
//    // IMAGE PATHS (comma separated)
//    @Column(columnDefinition = "TEXT")
//    private String truckImages;
//
//    @Column(columnDefinition = "TEXT")
//    private String driverDocuments;
//
//    // AUDIT
//    private LocalDateTime createdAt;
//    private LocalDateTime updatedAt;
//
//    @PrePersist
//    public void onCreate() {
//        createdAt = LocalDateTime.now();
//        updatedAt = LocalDateTime.now();
//    }
//
//    @PreUpdate
//    public void onUpdate() {
//        updatedAt = LocalDateTime.now();
//    }
//
//    // GETTERS & SETTERS
//    public Long getId() { return id; }
//
//    public String getFullName() { return fullName; }
//    public void setFullName(String fullName) { this.fullName = fullName; }
//
//    public String getPhoneNumber() { return phoneNumber; }
//    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
//
//    public String getEmail() { return email; }
//    public void setEmail(String email) { this.email = email; }
//
//    public String getPassword() { return password; }
//    public void setPassword(String password) { this.password = password; }
//
//    public String getLicenseNumber() { return licenseNumber; }
//    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
//
//    public String getStatus() { return status; }
//    public void setStatus(String status) { this.status = status; }
//
//    public String getTruckNumber() { return truckNumber; }
//    public void setTruckNumber(String truckNumber) { this.truckNumber = truckNumber; }
//
//    public String getTruckType() { return truckType; }
//    public void setTruckType(String truckType) { this.truckType = truckType; }
//
//    public String getTruckCapacity() { return truckCapacity; }
//    public void setTruckCapacity(String truckCapacity) { this.truckCapacity = truckCapacity; }
//
//    public String getTruckModel() { return truckModel; }
//    public void setTruckModel(String truckModel) { this.truckModel = truckModel; }
//
//    public String getTruckImages() { return truckImages; }
//    public void setTruckImages(String truckImages) { this.truckImages = truckImages; }
//
//    public String getDriverDocuments() { return driverDocuments; }
//    public void setDriverDocuments(String driverDocuments) { this.driverDocuments = driverDocuments; }
//}
