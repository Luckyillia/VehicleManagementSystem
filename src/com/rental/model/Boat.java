package com.rental.model;

import com.rental.util.Rentable;

public class Boat extends Vehicel implements Rentable{
    public Boat(String marka, String model, int rok){
        super(marka, model, rok);
    }
    @Override
    public double rent(int dni) {
        return dni * 120.0;
    }
}
