package com.example.truckbooking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pricing_config")
public class PricingConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String vehicleType;

    private double baseFare;
    private double ratePerKm;
    private double ratePerKg;
    private int freeWaitingMinutes;
    private double waitingChargePerHour;
    private double referenceDieselPrice;
    private double fuelMultiplier;
    private double backhaulDiscountPercentage;

    public Long getId() {
        return id;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getBaseFare() {
        return baseFare;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    public double getRatePerKg() {
        return ratePerKg;
    }

    public int getFreeWaitingMinutes() {
        return freeWaitingMinutes;
    }

    public double getWaitingChargePerHour() {
        return waitingChargePerHour;
    }

    public double getReferenceDieselPrice() {
        return referenceDieselPrice;
    }

    public double getFuelMultiplier() {
        return fuelMultiplier;
    }

    public double getBackhaulDiscountPercentage() {
        return backhaulDiscountPercentage;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public void setBaseFare(double baseFare) {
        this.baseFare = baseFare;
    }

    public void setRatePerKm(double ratePerKm) {
        this.ratePerKm = ratePerKm;
    }

    public void setRatePerKg(double ratePerKg) {
        this.ratePerKg = ratePerKg;
    }

    public void setFreeWaitingMinutes(int freeWaitingMinutes) {
        this.freeWaitingMinutes = freeWaitingMinutes;
    }

    public void setWaitingChargePerHour(double waitingChargePerHour) {
        this.waitingChargePerHour = waitingChargePerHour;
    }

    public void setReferenceDieselPrice(double referenceDieselPrice) {
        this.referenceDieselPrice = referenceDieselPrice;
    }

    public void setFuelMultiplier(double fuelMultiplier) {
        this.fuelMultiplier = fuelMultiplier;
    }

    public void setBackhaulDiscountPercentage(double backhaulDiscountPercentage) {
        this.backhaulDiscountPercentage = backhaulDiscountPercentage;
    }
}
