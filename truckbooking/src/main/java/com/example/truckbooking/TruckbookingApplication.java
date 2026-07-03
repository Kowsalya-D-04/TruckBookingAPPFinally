package com.example.truckbooking;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TruckbookingApplication {
    public static void main(String[] args) {
        SpringApplication.run(TruckbookingApplication.class, args);
        System.out.println("🚚 Truck Booking App Started Successfully!");
        
    }
}