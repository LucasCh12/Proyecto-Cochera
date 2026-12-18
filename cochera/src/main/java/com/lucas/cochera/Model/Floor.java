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
            slots.add(new Slot(i, floorNumber));
        }
    }

    public boolean checkIsFull(){
        for(Slot s : slots){
            if(s.getOcuppied() == false){
                return false;
            }
        }
        return true;
    }

    public ArrayList<Slot> getSlots(){
        return slots;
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
        if(checkIsFull()){
            isFull = true;
        }
    }

    public boolean isSlotInRange(int slotNumber){
        return slotNumber >= 0 && slotNumber < slotCant;
    }

    public void removeVehiculeInSlot(int slotNumber){
        if(isSlotInRange(slotNumber)){
            Slot slotCurrent = slots.get(slotNumber);
            slotCurrent.removeVehicleInSlot();
            if(checkIsFull()){
                isFull = false;;
            }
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

    public Slot getSlot(int slotNumber) { return slots.get(slotNumber); }

    public int getSlotCant(){
        return slotCant;
    }

    public int getFloorNumber (){
        return this.floorNumber;
    }

    public boolean checkIfSlotIsOcuppied(int slotNumber){
        return slots.get(slotNumber).getOcuppied();
    }

    public boolean getIsFull(){
        return isFull;
    }
}
