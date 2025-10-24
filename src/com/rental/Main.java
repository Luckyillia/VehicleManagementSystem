package com.rental;

import com.rental.model.*;
import com.rental.controller.RentalController;
import com.rental.ui.DisplayManager;
import com.rental.ui.MenuManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DisplayManager.displayWelcome();

        List<Vehicel> flota = initializeFleet();
        DisplayManager.displayAvailableVehicles(flota);

        Scanner scanner = new Scanner(System.in);
        MenuManager menuManager = new MenuManager(scanner);
        RentalController controller = new RentalController(flota, menuManager);

        runMainLoop(controller, menuManager);

        scanner.close();
    }

    private static List<Vehicel> initializeFleet() {
        List<Vehicel> flota = new ArrayList<>();
        flota.add(new Car("Toyota", "Corolla", 2022));
        flota.add(new Car("BMW", "X5", 2023));
        flota.add(new Truck("Volvo", "FH16", 2021));
        flota.add(new Truck("MAN", "TGX", 2020));
        flota.add(new Motorcycle("Harley-Davidson", "Street 750", 2022));
        flota.add(new Motorcycle("Honda", "CB500F", 2023));
        flota.add(new Boat("Yamaha", "Jet Ski", 2022));
        flota.add(new Boat("Sea-Doo", "GTI", 2023));
        return flota;
    }

    private static void runMainLoop(RentalController controller, MenuManager menuManager) {
        boolean kontynuuj = true;

        while (kontynuuj) {
            menuManager.displayMainMenu();
            int opcja = menuManager.getMenuChoice();

            switch (opcja) {
                case 1:
                    controller.rentSingleVehicle();
                    break;
                case 2:
                    controller.displayPricing();
                    break;
                case 3:
                    controller.rentRandomVehicle();
                    break;
                case 4:
                    controller.rentMultipleVehicles();
                    break;
                case 5:
                    controller.displayAvailableVehicles();
                    break;
                case 6:
                    controller.displayActiveRentals();
                    break;
                case 7:
                    controller.displayRentalHistory();
                    break;
                case 8:
                    controller.displayRentalStats();
                    break;
                case 9:
                    controller.cancelRental();
                    break;
                case 10:
                    kontynuuj = false;
                    DisplayManager.displayGoodbye();
                    break;
                default:
                    if (opcja != -1) {
                        DisplayManager.displayInvalidOption();
                    }
            }
        }
    }
}