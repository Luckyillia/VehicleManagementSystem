package com.rental.model;

import com.rental.util.Rentable;

public class Car extends Vehicel implements Rentable{
    public Car(String marka, String model, int rok){
        super(marka, model, rok);
    }
    @Override
    public double rent(int dni) {
        return dni * 100.0;
    }
}
