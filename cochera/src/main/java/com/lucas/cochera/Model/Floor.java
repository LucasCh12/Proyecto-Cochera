package com.lucas.cochera.Model;

import java.util.ArrayList;

public class Floor {
    private int floorNumber;
    private boolean isFull;
    private ArrayList<Slot> slots;
    private int slotCant;

    public Floor(int floorNumber, int slotCant){
        this.floorNumber = floorNumber;
        this.slotCant = slotCant;
        slots = new ArrayList<>();
        setSlots();
        this.isFull = false;
    }

    public void setSlots(){
        for(int i = 0; i < slotCant; i++){
            slots.add(new Slot(i));
        }
    }

    public boolean isFull(){
        for(Slot s : slots){
            if(s.getOcuppied() == false){
                return false;
            }
        }
        return true;
    }

    public void setVehiculeInSlot(int slotNumber, Vehicle vehicule, int cantOfHours){
        if(slotNumber < 0 || slotNumber >= slotCant){
            throw new IllegalArgumentException("Slot fuera de rango: " + slotNumber);
        }
        Slot slotCurrent = slots.get(slotNumber);
        if(slotCurrent.getOcuppied()){
            throw new IllegalStateException("Slot ya ocupado: " + slotNumber);
        }
        slotCurrent.setVehicule(vehicule, cantOfHours);
    }

    public boolean isSlotInRange(int slotNumber){
        return slotNumber >= 0 && slotNumber < slotCant;
    }

    public void removeVehiculeInSlot(int slotNumber){
        if(isSlotInRange(slotNumber)){
            Slot slotCurrent = slots.get(slotNumber);
            slotCurrent.removeVehicleInSlot();
        }
    }

    public ArrayList<Slot> getAvalibleSlots(){
        ArrayList<Slot> avalibleSlots = new ArrayList<>();
        for(Slot s : slots){
            if(s.getOcuppied() == false){
                avalibleSlots.add(s);
            }
        }
        return avalibleSlots;
    }

    public ArrayList<Slot> getOcuppiedSlots(){
        ArrayList<Slot> ocuppiedSlots = new ArrayList<>();
        for(Slot s : slots){
            if(s.getOcuppied() == true){
                ocuppiedSlots.add(s);
            }
        }
        return ocuppiedSlots;

    }

    public String getSlotData(int slotNumber){
        return slots.get(slotNumber).toString();
    }

    public int getSlotCant(){
        return slotCant;
    }

    public boolean checkIfSlotIsOcuppied(int slotNumber){
        return slots.get(slotNumber).getOcuppied();
    }

    @Override
    public String toString(){
        String out = "";
        for(int i = 0; i< slotCant; i++){
            int currentSlotNumber = i+1;
            String slotStatus = slots.get(i).getStatus();
            if(slotStatus.equals("Ocupado")){
                String vehiclePlate = slots.get(i).getVehiclePlate();
                out += "| " + "Piso " + (floorNumber+1) + " | " + "Slot " + currentSlotNumber + " |" + slotStatus + " |" + vehiclePlate + " |";
            }
            else{
                out += "| "+  "Piso " + (floorNumber+1) + " | " + "Slot " + currentSlotNumber + " | " + slotStatus + " |";
            }
            if(i < slotCant -1) out += "\n";
        }
        return out;

    }

}
