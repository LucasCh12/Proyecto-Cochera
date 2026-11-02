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
        for(int i = 1; i <= slotCant; i++){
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
        if(getSlotOcuppied(slotNumber)){
            Slot slotCurrent = slots.get(slotNumber);
            slotCurrent.setVehicule(vehicule, cantOfHours);
            slots.add(slotCurrent);
        }
    }

    public boolean getSlotOcuppied(int slotNumber){
        return slotNumber >= 1 && slotNumber < slotCant;
    }

    public void removeVehiculeInSlot(int slotNumber){
        if(getSlotOcuppied(slotNumber)){
            Slot slotCurrent = slots.get(slotNumber);
            slotCurrent.removeVehicleInSlot();
            slots.add(slotCurrent);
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

    @Override
    public String toString(){
        String out = "";
        for(int i = 0; i< slotCant; i++){
            int currentSlotNumber = i+1;
            String slotStatus = slots.get(i).getStatus();
            if(slotStatus.equals("Ocupado")){
                String vehiclePlate = slots.get(i).getVehiclePlate();
                out += "| " + "Piso " + (floorNumber+1) + " | " + "Slot " + currentSlotNumber + " |" + slotStatus + " |" + vehiclePlate;
            }
            out += "| "+  "Piso " + (floorNumber+1) + " | " + "Slot " + currentSlotNumber + " | " + slotStatus + " |";
            if(i < slotCant -1) out += "\n";
        }
        return out;

    }

}
