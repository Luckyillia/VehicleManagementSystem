package com.rental.ui;

import com.rental.model.Vehicel;
import com.rental.model.Rental;
import java.util.List;

public class DisplayManager {

    public static void displayWelcome() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   🚗 SYSTEM WYNAJMU POJAZDÓW 🚗        ║");
        System.out.println("╚════════════════════════════════════════╝\n");
    }

    public static void displayAvailableVehicles(List<Vehicel> flota) {
        if (flota.isEmpty()) {
            System.out.println("\n❌ Brak dostępnych pojazdów!");
            return;
        }

        System.out.println("\n📋 DOSTĘPNE POJAZDY (" + flota.size() + "):\n");
        displayVehiclesByCategory(flota);
    }

    public static void displayVehiclesByCategory(List<Vehicel> flota) {
        int index = 1;

        // Samochody
        System.out.println("🚗 SAMOCHODY OSOBOWE:");
        int carsCount = 0;
        for (Vehicel v : flota) {
            if (v.getClass().getSimpleName().equals("Car")) {
                System.out.println("   " + index + ". " + v.getInfo() + " → 100 PLN/dzień");
                index++;
                carsCount++;
            }
        }
        if (carsCount == 0) System.out.println("   Brak dostępnych");
        System.out.println();

        // Ciężarówki
        System.out.println("🚚 CIĘŻARÓWKI:");
        int trucksCount = 0;
        for (Vehicel v : flota) {
            if (v.getClass().getSimpleName().equals("Truck")) {
                System.out.println("   " + index + ". " + v.getInfo() + " → 150 PLN/dzień");
                index++;
                trucksCount++;
            }
        }
        if (trucksCount == 0) System.out.println("   Brak dostępnych");
        System.out.println();

        // Motocykle
        System.out.println("🏍️  MOTOCYKLE:");
        int bikesCount = 0;
        for (Vehicel v : flota) {
            if (v.getClass().getSimpleName().equals("Motorcycle")) {
                System.out.println("   " + index + ". " + v.getInfo() + " → 70 PLN/dzień");
                index++;
                bikesCount++;
            }
        }
        if (bikesCount == 0) System.out.println("   Brak dostępnych");
        System.out.println();

        // Łodzie
        System.out.println("⛵ ŁODZIE/JET SKI:");
        int boatsCount = 0;
        for (Vehicel v : flota) {
            if (v.getClass().getSimpleName().equals("Boat")) {
                System.out.println("   " + index + ". " + v.getInfo() + " → 120 PLN/dzień");
                index++;
                boatsCount++;
            }
        }
        if (boatsCount == 0) System.out.println("   Brak dostępnych");
        System.out.println();
    }

    public static void displayPricing() {
        System.out.println("\n💰 CENNIK WYNAJMU (za dzień):");
        System.out.println("┌─────────────────────────────────┐");
        System.out.println("│ Samochód osobowy:    100 PLN    │");
        System.out.println("│ Ciężarówka:          150 PLN    │");
        System.out.println("│ Motocykl:             70 PLN    │");
        System.out.println("│ Łódź/Jet Ski:        120 PLN    │");
        System.out.println("└─────────────────────────────────┘");
    }

    public static void displayRentalConfirmation() {
        System.out.println("\n✅ POTWIERDZENIE WYNAJMU:");
    }

    public static void displayRentedVehicles() {
        System.out.println("\n✅ WYNAJĘTE POJAZDY:");
    }

    public static void displayVehicleRemoved() {
        System.out.println("🗑️  Pojazd usunięty z dostępnych pojazdów.");
    }

    public static void displayVehiclesRemoved(int count) {
        System.out.println("🗑️  " + count + " pojazd(ów) usunięty(ch) z dostępnych pojazdów.");
    }

    public static void displayTotalCost(double cost) {
        System.out.println("─────────────────────────────────");
        System.out.println("💵 SUMA KOSZTÓW: " + cost + " PLN");
    }

    public static void displayGoodbye() {
        System.out.println("\n✅ Dziękujemy za korzystanie z naszego systemu!");
    }

    public static void displayRandomVehicle() {
        System.out.println("\n🎲 LOSOWY POJAZD:");
    }

    public static void displayError(String message) {
        System.out.println("❌ " + message);
    }

    public static void displayInvalidVehicleNumber() {
        displayError("Nieprawidłowy numer pojazdu!");
    }

    public static void displayInvalidDays() {
        displayError("Liczba dni musi być większa od 0!");
    }

    public static void displayNoVehiclesAvailable() {
        displayError("Brak dostępnych pojazdów!");
    }

    public static void displayInvalidNumberOfVehicles() {
        displayError("Nieprawidłowa liczba pojazdów!");
    }

    public static void displayInvalidOption() {
        displayError("Nieprawidłowa opcja!");
    }

    public static void displayActiveRentals(List<Rental> rentals) {
        if (rentals.isEmpty()) {
            System.out.println("\n❌ Brak aktywnych wynajmów!");
            return;
        }

        System.out.println("\n🔴 AKTYWNE WYNAJMY (" + rentals.size() + "):\n");
        for (int i = 0; i < rentals.size(); i++) {
            System.out.println((i + 1) + ". " + rentals.get(i).toString());
        }
    }

    public static void displayRentalHistory(List<Rental> rentals) {
        if (rentals.isEmpty()) {
            System.out.println("\n❌ Historia wynajmów jest pusta!");
            return;
        }

        System.out.println("\n📜 HISTORIA WYNAJMÓW (" + rentals.size() + "):\n");
        for (int i = 0; i < rentals.size(); i++) {
            String status = rentals.get(i).isActive() ? "🟢 AKTYWNY" : "🔴 ANULOWANY";
            System.out.println((i + 1) + ". " + status + " | " + rentals.get(i).toString());
        }
    }

    public static void displayRentalStats(int total, int active, double revenue) {
        System.out.println("\n📊 STATYSTYKI WYNAJMÓW:");
        System.out.println("┌─────────────────────────────────┐");
        System.out.println("│ Łącznie wynajmów:      " + String.format("%3d", total) + "    │");
        System.out.println("│ Aktywne wynajmy:       " + String.format("%3d", active) + "    │");
        System.out.println("│ Przychód (PLN):        " + String.format("%7.2f", revenue) + " │");
        System.out.println("└─────────────────────────────────┘");
    }

    public static void displayRentalCancelled() {
        System.out.println("✅ Wynajęcie zostało anulowane!");
    }

    public static void displayRentalAdded() {
        System.out.println("✅ Wynajęcie dodane do historii!");
    }
}
