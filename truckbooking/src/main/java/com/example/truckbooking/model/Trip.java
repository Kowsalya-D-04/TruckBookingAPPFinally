package com.example.truckbooking.model;




import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "trips")
public class Trip {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true)
    private String tripId; // TRIP101
    
    @Column(nullable = false)
    private String truckNumber;
    
    private String driverName;
    private String driverPhone;
    
    @Column(nullable = false)
    private String tripStatus = "ASSIGNED"; // ASSIGNED, PICKUP_REACHED, IN_PROGRESS, DELIVERED, COMPLETED
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id")
    private Driver driver;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "load_request_id", nullable = false)
    private LoadRequest loadRequest;
    
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    
    // Additional fields for trip details
    private String pickupLocation;
    private String dropLocation;
    private String loadType;
    private Double weight;
    private String pickupTime;
    
    // Constructors
    public Trip() {}
    
    public Trip(String tripId, String truckNumber, String driverName, String driverPhone) {
        this.tripId = tripId;
        this.truckNumber = truckNumber;
        this.driverName = driverName;
        this.driverPhone = driverPhone;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTripId() { return tripId; }
    public void setTripId(String tripId) { this.tripId = tripId; }
    
    public String getTruckNumber() { return truckNumber; }
    public void setTruckNumber(String truckNumber) { this.truckNumber = truckNumber; }
    
    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }
    
    public String getDriverPhone() { return driverPhone; }
    public void setDriverPhone(String driverPhone) { this.driverPhone = driverPhone; }
    
    public String getTripStatus() { return tripStatus; }
    public void setTripStatus(String tripStatus) { this.tripStatus = tripStatus; }
    
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
    
    public LoadRequest getLoadRequest() { return loadRequest; }
    public void setLoadRequest(LoadRequest loadRequest) { this.loadRequest = loadRequest; }
    
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    
    public String getPickupLocation() { return pickupLocation; }
    public void setPickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; }
    
    public String getDropLocation() { return dropLocation; }
    public void setDropLocation(String dropLocation) { this.dropLocation = dropLocation; }
    
    public String getLoadType() { return loadType; }
    public void setLoadType(String loadType) { this.loadType = loadType; }
    
    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }
    
    public String getPickupTime() { return pickupTime; }
    public void setPickupTime(String pickupTime) { this.pickupTime = pickupTime; }

	public void setStatus(String string) {
		// TODO Auto-generated method stub
		
	}
}