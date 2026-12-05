package com.lucas.cochera.Model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Slot {

    private int slotNumber;
    private boolean isOcuppied;
    private Vehicle vehicleInSlot;
    private ArrayList<Ticket> slotRecord;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private int floorNumber;

    public Slot(int slotNumber, int floorNumber) {
        this.slotNumber = slotNumber;
        this.isOcuppied = false;
        this.vehicleInSlot = null;
        this.slotRecord = new ArrayList<>();
    }

    public int getFloorNumber(){
        return this.floorNumber;
    }

    public void setVehicule(Vehicle vehicule, int cantOfHours) {
        if(isOcuppied == false){
            this.vehicleInSlot = vehicule;
            this.checkOut = LocalDateTime.now().plusHours(cantOfHours);
            this.checkIn = LocalDateTime.now();
            isOcuppied = true;
        }
    }

    public boolean hasExtraCharge(){
        LocalDateTime actual = LocalDateTime.now();
        if(actual.isEqual(checkOut) || actual.isBefore(checkOut)) return false;
        return true;
    }

    public void removeVehicleInSlot() {
        if(isOcuppied == true){
            Ticket ticket = new Ticket(vehicleInSlot, checkIn, checkOut);
            slotRecord.add(ticket);
            isOcuppied = false;
            vehicleInSlot = null;
            checkIn = null;
            checkOut = null;
        }
    }

    public int getSlotNumber(){
        return slotNumber;
    }

    public boolean getOcuppied(){
        return this.isOcuppied;
    }

    public String getStatus(){
        if(isOcuppied == false){
          return "Disponible";
        }
        return "Ocupado";
    }

    public String getVehiclePlate(){
        return vehicleInSlot.getVehiclePlate();
    }

    public ArrayList<Ticket> getSlotRecord(){
        if(slotRecord.size() == 0){
            throw new IllegalStateException("No hubo vehiculos registrados en este slot");
        }
        return slotRecord;
    }

    public Vehicle getVehicle(){
        return this.vehicleInSlot;
    }

    public LocalDateTime getCheckIn(){
        return checkIn;
    }

    public LocalDateTime getCheckOut(){
        return checkOut;
    }



}