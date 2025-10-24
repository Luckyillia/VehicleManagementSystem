package com.rental.service;

import com.rental.model.Rental;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RentalHistory {
    private List<Rental> rentals;

    public RentalHistory() {
        this.rentals = new ArrayList<>();
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public List<Rental> getAllRentals() {
        return new ArrayList<>(rentals);
    }

    public List<Rental> getActiveRentals() {
        return rentals.stream()
                .filter(Rental::isActive)
                .collect(Collectors.toList());
    }

    public List<Rental> getCancelledRentals() {
        return rentals.stream()
                .filter(r -> !r.isActive())
                .collect(Collectors.toList());
    }

    public Rental getRentalById(int index) {
        if (index >= 0 && index < rentals.size()) {
            return rentals.get(index);
        }
        return null;
    }

    public int getTotalRentals() {
        return rentals.size();
    }

    public int getActiveRentalsCount() {
        return (int) rentals.stream().filter(Rental::isActive).count();
    }

    public double getTotalRevenue() {
        return rentals.stream()
                .filter(Rental::isActive)
                .mapToDouble(Rental::getCost)
                .sum();
    }

    public void clear() {
        rentals.clear();
    }
}
