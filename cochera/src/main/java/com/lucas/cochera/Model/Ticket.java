package com.lucas.cochera.Model;

import java.time.Duration;
import java.time.LocalDateTime;

public class Ticket {
    private float totalFee;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private String vehiclePlate;
    private VehicleType vehicleT;

    public Ticket(Vehicle vehicle, LocalDateTime checkIn, LocalDateTime checkOut){
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.vehiclePlate = vehicle.getVehiclePlate();
        this.vehicleT = vehicle.getVehicleType();
        this.totalFee = calculateTotalFeee();
    }

    public String getVehicleTypeString(){
        return vehicleT.toString();
    }

    private boolean hasExtraCharge(){
        LocalDateTime actual = LocalDateTime.now();
        if(actual.isEqual(checkOut) || actual.isBefore(checkOut)) return false;
        return true;
    }

    private float calculateTotalFeee(){
        float pricePerHour = vehicleT.getPricePerHour();
        float totalFee = pricePerHour;
        if(hasExtraCharge()){
            float extra = vehicleT.getExtraCharge();
            Duration duration = Duration.between(checkOut, LocalDateTime.now());
            long extraMinutes = duration.toMinutes();
            totalFee += pricePerHour * extra * extraMinutes;
        }
        return totalFee;
    }

    public float getTotalFee(){
        return totalFee;
    }

    public LocalDateTime getCheckIn(){
        return checkIn;
    }

    public LocalDateTime getCheckOut(){
        return checkOut;
    }

    public String getVehiclePlate(){
        return vehiclePlate;
    }
}
