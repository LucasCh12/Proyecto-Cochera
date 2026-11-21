package com.lucas.cochera.Model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Slot {

    private static final DateTimeFormatter HORA_FORMAT =
            DateTimeFormatter.ofPattern("HH:mm");

    private int slotNumber;
    private boolean isOcuppied;
    private Vehicle vehicleInSlot;
    private ArrayList<Ticket> slotRecord;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;

    public Slot(int slotNumber) {
        this.slotNumber = slotNumber;
        this.isOcuppied = false;
        this.vehicleInSlot = null;
        this.slotRecord = new ArrayList<>();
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

    @Override
    public String toString(){

        String out = "=============================" + "\n";
        out += "Datos del Vehiculo" + "\n";
        out += "=============================" + "\n";

        if(vehicleInSlot == null || checkIn == null || checkOut == null){
            out += "Slot sin vehiculo asignado" + "\n";
            out += "=============================" + "\n";
            return out;
        }

        out += vehicleInSlot.toString() + "\n";
        out += "Hora de ingreso del vehiculo: " + checkIn.toLocalTime().format(HORA_FORMAT) + "\n";
        out += "Hora prevista del egreso del vehiculo: " + checkOut.toLocalTime().format(HORA_FORMAT) + "\n";
        if(hasExtraCharge()){
            out += "Cuenta con cargo extra" + "\n";
        }
        else{
            out += "No cuenta con cargo extra" + "\n";
        }
        out += "=============================" + "\n";
        return out;
    }

}