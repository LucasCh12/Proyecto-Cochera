package com.lucas.cochera.Model;

import java.util.ArrayList;
import java.util.Date;

public class ParkingEngine implements ParkingEngineInterface {

    private ArrayList<Floor> floors;
    private int numberOfFloors;
    private UserType userT;
    private int currentFloor;
    private String adminPassw;

    public ParkingEngine(String adminPassw, int numberOfFloors){
        this.adminPassw = adminPassw;
        this.numberOfFloors = numberOfFloors;
        userT = UserType.ADMIN;
        currentFloor = 0;
        this.floors = new ArrayList<>();
    }

    public void createFloor(int slotCant){
        floors.add(new Floor(numberOfFloors++,slotCant));
        if(currentFloor == 0) currentFloor = 1;
    }

    @Override
    public void listAvalibleSlots() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listAvalibleSlots'");
    }

    @Override
    public void listOcuppiedSlots() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listOcuppiedSlots'");
    }

    @Override
    public Date getTimeLeftSlot(int floor, int slotNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getTimeLeftSlot'");
    }

    @Override
    public void setVehiculeInSlot(int floor, int slotNumber, Vehicule vehicule) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setVehiculeInSlot'");
    }

    @Override
    public Vehicule getVehiculeInSlot(int floor, int slotNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getVehiculeInSlot'");
    }

    @Override
    public void addNewFloor(int slotNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addNewFloor'");
    }

    @Override
    public void removeVehiculeInSlot(int floorN, int slotNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'removeVehiculeInSlot'");
    }

    @Override
    public void showFirstAvalibleSlot() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'showFirstAvalibleSlot'");
    }

    @Override
    public void changeFloor(int floorNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'changeFloor'");
    }
    
}
