package com.lucas.cochera.Model;

public enum VehicleType {
    BIKE(1000.0f,0.05f),
    CAR(2000.0f, 0.07f),
    TRUCK(3000.0f, 0.09f);

    private float pricePerHour;
    private float extraCharge;

    private VehicleType(float pricePerHour, float extraCharge){
        this.pricePerHour = pricePerHour;
        this.extraCharge = extraCharge;
    }

    public float getPricePerHour(){
        return pricePerHour;
    }

    public float getExtraCharge(){
        return extraCharge;
    }

}
