package com.rental.controller;

import com.rental.model.Vehicel;
import com.rental.model.Rental;
import com.rental.service.RentalService;
import com.rental.service.RentalHistory;
import com.rental.ui.DisplayManager;
import com.rental.ui.MenuManager;
import com.rental.util.Rentable;
import java.util.ArrayList;
import java.util.List;

public class RentalController {
    private List<Vehicel> flota;
    private MenuManager menuManager;
    private RentalHistory rentalHistory;

    public RentalController(List<Vehicel> flota, MenuManager menuManager) {
        this.flota = flota;
        this.menuManager = menuManager;
        this.rentalHistory = new RentalHistory();
    }

    public void rentSingleVehicle() {
        if (flota.isEmpty()) {
            DisplayManager.displayNoVehiclesAvailable();
            return;
        }

        DisplayManager.displayAvailableVehicles(flota);
        int numer = menuManager.getVehicleNumber(flota.size());

        if (numer < 1 || numer > flota.size()) {
            DisplayManager.displayInvalidVehicleNumber();
            return;
        }

        int dni = menuManager.getRentalDays();
        if (dni <= 0) {
            DisplayManager.displayInvalidDays();
            return;
        }

        DisplayManager.displayRentalConfirmation();
        Vehicel wynajety = flota.get(numer - 1);
        double cost = ((Rentable) wynajety).rent(dni);
        RentalService.Rent((Rentable) wynajety, dni);
        
        // Dodaj do historii
        Rental rental = new Rental(wynajety, dni, cost);
        rentalHistory.addRental(rental);
        DisplayManager.displayRentalAdded();
        
        flota.remove(numer - 1);
        DisplayManager.displayVehicleRemoved();
    }

    public void rentRandomVehicle() {
        if (flota.isEmpty()) {
            DisplayManager.displayNoVehiclesAvailable();
            return;
        }

        int losowy = (int) (Math.random() * flota.size());
        DisplayManager.displayRandomVehicle();
        Vehicel wynajety = flota.get(losowy);
        double cost = ((Rentable) wynajety).rent(3);
        RentalService.Rent((Rentable) wynajety, 3);
        
        // Dodaj do historii
        Rental rental = new Rental(wynajety, 3, cost);
        rentalHistory.addRental(rental);
        DisplayManager.displayRentalAdded();
        
        flota.remove(losowy);
        DisplayManager.displayVehicleRemoved();
    }

    public void rentMultipleVehicles() {
        if (flota.isEmpty()) {
            DisplayManager.displayNoVehiclesAvailable();
            return;
        }

        int liczba = menuManager.getNumberOfVehicles(flota.size());
        if (liczba <= 0 || liczba > flota.size()) {
            DisplayManager.displayInvalidNumberOfVehicles();
            return;
        }

        int dni = menuManager.getRentalDays();
        if (dni <= 0) {
            DisplayManager.displayInvalidDays();
            return;
        }

        DisplayManager.displayRentedVehicles();
        double sumaKosztow = 0;
        List<Vehicel> wynajete = new ArrayList<>();

        for (int i = 0; i < liczba; i++) {
            Vehicel pojazd = flota.get(i);
            double koszt = ((Rentable) pojazd).rent(dni);
            System.out.println((i + 1) + ". " + pojazd.getInfo() + " → " + koszt + " PLN");
            sumaKosztow += koszt;
            wynajete.add(pojazd);
            
            // Dodaj każdy pojazd do historii
            Rental rental = new Rental(pojazd, dni, koszt);
            rentalHistory.addRental(rental);
        }

        flota.removeAll(wynajete);
        DisplayManager.displayTotalCost(sumaKosztow);
        DisplayManager.displayVehiclesRemoved(liczba);
        DisplayManager.displayRentalAdded();
    }

    public void displayAvailableVehicles() {
        DisplayManager.displayAvailableVehicles(flota);
    }

    public void displayPricing() {
        DisplayManager.displayPricing();
    }

    public int getFleetSize() {
        return flota.size();
    }

    public void displayActiveRentals() {
        List<Rental> activeRentals = rentalHistory.getActiveRentals();
        DisplayManager.displayActiveRentals(activeRentals);
    }

    public void displayRentalHistory() {
        List<Rental> allRentals = rentalHistory.getAllRentals();
        DisplayManager.displayRentalHistory(allRentals);
    }

    public void displayRentalStats() {
        int total = rentalHistory.getTotalRentals();
        int active = rentalHistory.getActiveRentalsCount();
        double revenue = rentalHistory.getTotalRevenue();
        DisplayManager.displayRentalStats(total, active, revenue);
    }

    public void cancelRental() {
        List<Rental> activeRentals = rentalHistory.getActiveRentals();
        
        if (activeRentals.isEmpty()) {
            DisplayManager.displayNoVehiclesAvailable();
            return;
        }

        DisplayManager.displayActiveRentals(activeRentals);
        int index = menuManager.getRentalIndexToCancel(activeRentals.size());

        if (index < 1 || index > activeRentals.size()) {
            DisplayManager.displayInvalidVehicleNumber();
            return;
        }

        Rental rentalToCancel = activeRentals.get(index - 1);
        rentalToCancel.cancel();
        
        // Zwróć pojazd do floty
        flota.add(rentalToCancel.getVehicle());
        
        DisplayManager.displayRentalCancelled();
    }
}
