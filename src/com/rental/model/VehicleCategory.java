package com.rental.model;

public enum VehicleCategory {
    CAR("🚗 Samochód osobowy", 100.0),
    TRUCK("🚚 Ciężarówka", 150.0),
    MOTORCYCLE("🏍️  Motocykl", 70.0),
    BOAT("⛵ Łódź/Jet Ski", 120.0);

    private final String displayName;
    private final double dailyRate;

    VehicleCategory(String displayName, double dailyRate) {
        this.displayName = displayName;
        this.dailyRate = dailyRate;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getDailyRate() {
        return dailyRate;
    }
}
