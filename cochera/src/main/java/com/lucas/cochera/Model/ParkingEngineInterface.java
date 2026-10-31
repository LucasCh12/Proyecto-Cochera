package com.lucas.cochera.Model;

import java.util.Date;

interface ParkingEngineInterface{
    void listAvalibleSlots();
    void listOcuppiedSlots();
    void showFirstAvalibleSlot();
    void changeFloor(int floorNumber);

    Date getTimeLeftSlot(int floor, int slotNumber);
    void setVehicleInSlot(int floor, int slotNumber, Vehicle vehicle);
    Vehicle getVehicleInSlot(int floor, int slotNumber);
    void removeVehicleInSlot(int floorN, int slotNumber);
    void addNewFloor(int slotNumber);

    
}
