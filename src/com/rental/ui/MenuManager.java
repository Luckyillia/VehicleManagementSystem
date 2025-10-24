package com.rental.ui;

import java.util.Scanner;

public class MenuManager {
    private Scanner scanner;

    public MenuManager(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMainMenu() {
        System.out.println("\n═══════════════════════════════════════");
        System.out.println("🔧 OPCJE:");
        System.out.println("1. Wynajmij pojazd");
        System.out.println("2. Wyświetl cennik");
        System.out.println("3. Wynajmij losowy pojazd");
        System.out.println("4. Wynajmij wiele pojazdów");
        System.out.println("5. Wyświetl dostępne pojazdy");
        System.out.println("6. Wyświetl aktywne wynajmy");
        System.out.println("7. Historia wynajmów");
        System.out.println("8. Statystyki wynajmów");
        System.out.println("9. Anuluj wynajęcie");
        System.out.println("10. Wyjdź");
        System.out.print("Wybierz opcję (1-10): ");
    }

    public int getMenuChoice() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            System.out.println("❌ Błąd: Wprowadź prawidłową liczbę!");
            scanner.nextLine();
            return -1;
        }
    }

    public int getVehicleNumber(int maxNumber) {
        System.out.print("\nPodaj numer pojazdu (1-" + maxNumber + "): ");
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            System.out.println("❌ Błąd: Wprowadź prawidłową liczbę!");
            scanner.nextLine();
            return -1;
        }
    }

    public int getRentalDays() {
        System.out.print("Podaj liczbę dni wynajmu: ");
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            System.out.println("❌ Błąd: Wprowadź prawidłową liczbę!");
            scanner.nextLine();
            return -1;
        }
    }

    public int getNumberOfVehicles(int maxNumber) {
        System.out.print("\nIle pojazdów chcesz wynająć? ");
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            System.out.println("❌ Błąd: Wprowadź prawidłową liczbę!");
            scanner.nextLine();
            return -1;
        }
    }

    public int getRentalIndexToCancel(int maxNumber) {
        System.out.print("\nPodaj numer wynajęcia do anulowania (1-" + maxNumber + "): ");
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            System.out.println("❌ Błąd: Wprowadź prawidłową liczbę!");
            scanner.nextLine();
            return -1;
        }
    }

    public Scanner getScanner() {
        return scanner;
    }
}
