package com.rental.model;

import com.rental.util.Rentable;

public class Truck extends Vehicel implements Rentable{
    public Truck(String marka, String model, int rok){
        super(marka, model, rok);
    }
    @Override
    public double rent(int dni) {
        return dni * 150.0;
    }
}
