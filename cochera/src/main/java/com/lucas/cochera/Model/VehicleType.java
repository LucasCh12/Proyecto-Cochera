package com.lucas.cochera.Model;

public enum VehicleType {
    BIKE(1000.0f,0.05f, "Moto"),
    CAR(2000.0f, 0.07f, "Auto"),
    TRUCK(3000.0f, 0.09f, "Camioneta");

    private float pricePerHour;
    private float extraCharge;
    private String type;

    private VehicleType(float pricePerHour, float extraCharge, String type){
        this.pricePerHour = pricePerHour;
        this.extraCharge = extraCharge;
        this.type = type;
    }

    public float getPricePerHour(){
        return pricePerHour;
    }

    public float getExtraCharge(){
        return extraCharge;
    }

    public String getType(){
        return type;
    }

}
