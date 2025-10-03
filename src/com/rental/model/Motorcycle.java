package com.rental.model;

import com.rental.util.Rentable;

public class Motorcycle extends Vehicel implements Rentable{
    public Motorcycle(String marka, String model, int rok){
        super(marka, model, rok);
    }
    @Override
    public double rent(int dni) {
        return dni * 70.0;
    }
}
