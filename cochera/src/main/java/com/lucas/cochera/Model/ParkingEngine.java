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

    public void getAdmin(String passw){
        if(passw.equals(adminPassw) && !checkAdmin()){
            userT = UserType.ADMIN;
        }
    }

    public void createFloor(int slotCant){
        if(checkAdmin()){
            floors.add(new Floor(numberOfFloors++,slotCant));
            if(currentFloor == 0) currentFloor = 1;
        }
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
    public void setVehicleInSlot(int floor, int slotNumber, Vehicle vehicle) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setVehicleInSlot'");
    }

    @Override
    public Vehicle getVehicleInSlot(int floor, int slotNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getVehicleInSlot'");
    }

    @Override
    public void addNewFloor(int slotNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addNewFloor'");
    }

    @Override
    public void removeVehicleInSlot(int floorN, int slotNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'removeVehicleInSlot'");
    }

    @Override
    public void showFirstAvalibleSlot() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'showFirstAvalibleSlot'");
    }

    private boolean isFloorNumberOK(int floorNumber){
        if(floorNumber < numberOfFloors && floorNumber > 1) return true;
        return false;
    }

    private boolean checkAdmin(){
        if(userT.equals(UserType.ADMIN)) return true;
        return false;
    }

    @Override
    public void changeFloor(int floorNumber) {
        if(checkAdmin()){
            if (floorNumber != this.numberOfFloors && isFloorNumberOK(floorNumber)){
                this.currentFloor = floorNumber;
            }  
        }
    }
    
}
