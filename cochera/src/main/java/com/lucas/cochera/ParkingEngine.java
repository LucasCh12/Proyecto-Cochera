package com.lucas.cochera;

import java.util.ArrayList;
import java.util.Date;

import com.lucas.cochera.Model.Floor;
import com.lucas.cochera.Model.Slot;
import com.lucas.cochera.Model.UserType;
import com.lucas.cochera.Model.Vehicle;

public class ParkingEngine {

    private ArrayList<Floor> floors;
    private int numberOfFloors;
    private UserType userT;
    private Floor currentFloor;
    private int currentFloorNumber;
    private String adminPassw;

    public ParkingEngine(){
        numberOfFloors = 0;
        currentFloorNumber = 0;
        this.floors = new ArrayList<>();
    }

    public String getUserType(){
        return userT.toString();
    }

    public int getCurrentFloorNumber(){
        return currentFloorNumber;
    }

    public void setAdminPassword(String adminPassw){
        this.adminPassw = adminPassw;
        userT = UserType.ADMIN;
    }

    public void getAdmin(String passw){
        if(passw.equals(adminPassw) && !checkAdmin()){
            userT = UserType.ADMIN;
        }
    }

    public void setNormalUser(){
        userT = UserType.NORMAL;
    }

    public void createFloor(int slotCant){
        if(checkAdmin()){
            Floor floorAux = new Floor(numberOfFloors, slotCant); 
            floors.add(floorAux);
            numberOfFloors++; 
            if(currentFloorNumber == 0){
                currentFloorNumber = 1;
                currentFloor = floors.get(0);
            }
        }
    }

    private boolean isFloorNumberOK(int floorNumber){
        if(floorNumber < numberOfFloors && floorNumber > 1) return true;
        return false;
    }

    private boolean checkAdmin(){
        if(userT.equals(UserType.ADMIN)) return true;
        return false;
    }

    
    public void changeFloor(int floorNumber) {
        if(checkAdmin()){
            if (floorNumber != this.numberOfFloors && isFloorNumberOK(floorNumber)){
                this.currentFloor = floors.get(floorNumber);
                this.currentFloorNumber = floorNumber;
            }  
        }
    }

    public void changeToAdmin(String passW){
        if(passW.equals(adminPassw) && userT.equals(UserType.NORMAL)){
            userT = UserType.ADMIN;
        }
    }

    public String getSlotsInCurrentFloor(){
        return currentFloor.toString();
    }
    
    public ArrayList<Slot> listAvalibleSlotsInCurrentFloor() {
        return currentFloor.getAvalibleSlots();
    }

    
    public void listOcuppiedSlotsInCurrentFloor() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listOcuppiedSlots'");
    }

    
    public Date getTimeLeftSlot(int slotNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getTimeLeftSlot'");
    }

    
    public void setVehicleInSlot(int slotNumber, Vehicle vehicle) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setVehicleInSlot'");
    }

    
    public Vehicle getVehicleInSlot(int slotNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getVehicleInSlot'");
    }

    
    public void addNewFloor(int slotNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addNewFloor'");
    }

    
    public void removeVehicleInSlot(int slotNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'removeVehicleInSlot'");
    }

    
    public void showFirstAvalibleSlot() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'showFirstAvalibleSlot'");
    }

    
}
