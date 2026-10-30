package com.lucas.cochera.Model;

import java.util.Date;

interface ParkingEngineInterface{
    void listAvalibleSlots();
    void listOcuppiedSlots();
    void showFirstAvalibleSlot();
    void changeFloor(int floorNumber);

    Date getTimeLeftSlot(int floor, int slotNumber);
    void setVehiculeInSlot(int floor, int slotNumber, Vehicule vehicule);
    Vehicule getVehiculeInSlot(int floor, int slotNumber);
    void removeVehiculeInSlot(int floorN, int slotNumber);
    void addNewFloor(int slotNumber);

    
}
