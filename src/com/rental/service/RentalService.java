package com.rental.service;
import com.rental.util.Rentable;
import com.rental.model.Vehicel;


public class RentalService {
    public static void Rent(Rentable pojazd, int dni){
        System.out.println("Wynajmujesz " + ((Vehicel) pojazd).getInfo());
        System.out.println("Liczba dni " + dni);
        System.out.println("Koszt wynajmu " + pojazd.rent(dni) + "PLN");
        System.out.println("-----------------");
    }
}
