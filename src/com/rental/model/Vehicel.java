package com.rental.model;

public abstract class Vehicel {
    private String marka;
    private String model;
    private int rok;

    public Vehicel(String marka, String model, int rok){
        this.marka = marka;
        this.model = model;
        this.rok = rok;
    }
    public String getInfo() {
        return marka + " " + model + " (" + rok + ")";
    }
}
