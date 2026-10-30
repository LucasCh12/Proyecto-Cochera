package com.lucas.cochera.Model;

import java.util.ArrayList;

public class Slot {

    private int slotNumber;
    private boolean isOcuppied;
    private Vehicule vehiculeInSlot;
    private ArrayList<Ticket> slotRecord;

    public Slot(int slotNumber) {
        this.slotNumber = slotNumber;
        this.isOcuppied = false;
        this.vehiculeInSlot = null;
        this.slotRecord = new ArrayList<>();
    }

    public void setVehicule(Vehicule vehicule) {
        this.vehiculeInSlot = vehicule;
        isOcuppied = true;
    }

    public void removeVehiculeInSlot() {
        vehiculeInSlot = null;
        isOcuppied = false;
    }
}
