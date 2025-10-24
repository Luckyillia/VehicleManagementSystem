package com.rental.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Rental {
    private Vehicel vehicle;
    private int days;
    private double cost;
    private LocalDateTime rentalDate;
    private String status; // "active" lub "cancelled"

    public Rental(Vehicel vehicle, int days, double cost) {
        this.vehicle = vehicle;
        this.days = days;
        this.cost = cost;
        this.rentalDate = LocalDateTime.now();
        this.status = "active";
    }

    public Vehicel getVehicle() {
        return vehicle;
    }

    public int getDays() {
        return days;
    }

    public double getCost() {
        return cost;
    }

    public LocalDateTime getRentalDate() {
        return rentalDate;
    }

    public String getStatus() {
        return status;
    }

    public void cancel() {
        this.status = "cancelled";
    }

    public boolean isActive() {
        return "active".equals(status);
    }

    public String getFormattedDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return rentalDate.format(formatter);
    }

    @Override
    public String toString() {
        return vehicle.getInfo() + " | " + days + " dni | " + cost + " PLN | " + getFormattedDate() + " | Status: " + status;
    }
}
