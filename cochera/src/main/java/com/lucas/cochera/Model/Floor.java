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
        setSlots();
        this.isFull = false;
    }

    public void setSlots(){
        for(int i = 1; i <= slotCant; i++){
            slots.add(new Slot(i));
        }
    }
}
