package com.lucas.cochera.Model;

public class Vehicle {
    
    private String vehiclePlate;
    private VehicleType vehicleT;

    public Vehicle(String vehiclePlate, VehicleType vehicleT){
        this.vehiclePlate = vehiclePlate;
        this.vehicleT = vehicleT;
    }

    public String getVehiclePlate(){
        return vehiclePlate;
    }

    public VehicleType getVehicleType(){
        return vehicleT;
    }
}
