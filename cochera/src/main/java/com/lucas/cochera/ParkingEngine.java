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

    public int getNumberOfFloors(){
        return numberOfFloors;
    }

    public void setNumberOfFloors(int numberOfFloors){
        this.numberOfFloors = numberOfFloors;
    }

    public void setCurrentFloorNumber(int currentFloorNumber){
        this.currentFloorNumber = currentFloorNumber;
    }

    public void setCurrentFloor(Floor currentFloor){
        this.currentFloor = currentFloor;
    }

    public void setFloors(ArrayList<Floor> floors){
        this.floors = floors;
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
            Floor floorAux = new Floor(floors.size(), slotCant);
            floors.add(floorAux);
            if(currentFloorNumber == 0){
                currentFloorNumber = 1;
                currentFloor = floors.get(0);
            }
        }
    }

    public boolean isFloorNumberOK(int floorNumber){
        if(floorNumber > numberOfFloors || floorNumber < 1) return false;
        return true;
    }

    private boolean checkAdmin(){
        if(userT.equals(UserType.ADMIN)) return true;
        return false;
    }

    public void changeFloor(int floorNumber) {
        if(!isFloorNumberOK(floorNumber)) throw new IndexOutOfBoundsException("Numero de piso incorrecto");
        currentFloor = floors.get(floorNumber-1);
        currentFloorNumber = floorNumber;
    }

    public void changeToAdmin(String passW){
        if(passW.equals(adminPassw) && userT.equals(UserType.NORMAL)){
            userT = UserType.ADMIN;
        }
    }

    public Floor getFloor(int floorNumber){
        return floors.get(floorNumber-1);
    }

    public ArrayList<Integer> searchVehicle(String vehiclePlate){
        ArrayList<Integer> out = new ArrayList<>();
        for(Floor f: floors){
            ArrayList<Slot> slots = f.getSlots();
            for(Slot s: slots){
                if(s.getOcuppied() && s.getVehiclePlate().equals(vehiclePlate)){
                    out.add(f.getFloorNumber()+1);
                    out.add(s.getSlotNumber()+1);
                }
            }
        }
        if(out.size() == 0) throw new IllegalStateException("El vehiculo no esta en la cochera");
        return out;
    }

    public Floor getCurrentFloor() { return currentFloor; }

    public Slot getSlot(int slotNumber) {
        if (slotNumber < 1 || slotNumber > currentFloor.getSlotCant()) throw new IllegalArgumentException("Slot fuera de rango: " + slotNumber);
        Slot out = currentFloor.getSlot(slotNumber - 1);
        if(!out.getOcuppied()) throw new IllegalStateException("No hay vehiculos en el slot");
        return out;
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

    
    public void setVehicleInSlot(int slotNumber, Vehicle vehicle, int cantOfHours) {
        if (cantOfHours <= 0)
            throw new IllegalStateException("Cantidad de horas incorrecta");

        Floor floor = floors.get(currentFloorNumber - 1); 
        int slotIndex = slotNumber - 1;
        if (slotIndex < 0 || slotIndex >= floor.getSlotCant())
            throw new IndexOutOfBoundsException("No existe este numero de Slot");

        if (isParkingFull())
            throw new IllegalStateException("El parking esta lleno, no se puede agregar mas vehiculos");
        if (floor.checkIfSlotIsOcuppied(slotIndex))
            throw new IllegalStateException("Slot ya ocupado");

        floor.setVehiculeInSlot(slotIndex, vehicle, cantOfHours);
    }

    public void setVehicleInSlot(int slotNumber, Vehicle vehicle, int cantOfHours, int floorNumber) {
        if (!isFloorNumberOK(floorNumber))
            throw new IndexOutOfBoundsException("Numero de piso incorrecto");
        if (cantOfHours <= 0)
            throw new IllegalStateException("Cantidad de horas incorrecta");

        Floor floor = floors.get(floorNumber - 1); 
        int slotIndex = slotNumber - 1;
        if (slotIndex < 0 || slotIndex >= floor.getSlotCant())
            throw new IndexOutOfBoundsException("No existe este numero de Slot");

        if (isParkingFull())
            throw new IllegalStateException("El parking esta lleno, no se puede agregar mas vehiculos");
        if (floor.checkIfSlotIsOcuppied(slotIndex))
            throw new IllegalStateException("Slot ya ocupado");

        floor.setVehiculeInSlot(slotIndex, vehicle, cantOfHours);
    }

    public void removeVehicleInSlot(int slotNumber) {
        int floorIndex = currentFloorNumber - 1;
        int slotIndex  = slotNumber - 1;  
        Floor floor = floors.get(floorIndex);
        if(slotIndex < 0 || slotIndex > floor.getSlotCant() ) throw new IndexOutOfBoundsException("No existe este numero de Slot");
        if (!floor.checkIfSlotIsOcuppied(slotIndex)) {
          throw new IllegalStateException("Slot sin auto para borrar"); 
        }
        floor.removeVehiculeInSlot(slotIndex); 
    }
    
    public boolean isParkingFull(){
        for(Floor f: floors){
            if(!f.getIsFull()){
                return false;
            }
        }
        return true;
    }

    public boolean checkCurrentFloorFull(){
        return currentFloor.getIsFull();
    }

    public String getFloorsWithSlotAvalible(){
        if(isParkingFull()) throw new IllegalStateException("La cochera esta llena");
        String out = "los pisos con slots disponibles son:";
        for(Floor f: floors) {
            if(f.getFloorNumber() + 1 != currentFloorNumber){
                if(!f.getIsFull()){
                    out += " " + (f.getFloorNumber() + 1) ;
                }
            }
        }
        return out;
    }
    
    @Override
    protected Object clone() throws CloneNotSupportedException {
        // TODO Auto-generated method stub
        return super.clone();
    }

    private boolean slotIsOcuppied(int slotNumber){
        return floors.get(currentFloorNumber-1).checkIfSlotIsOcuppied(slotNumber-1);
    }

    
    public void addNewFloor(int slotNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addNewFloor'");
    }

    
    public void showFirstAvalibleSlot() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'showFirstAvalibleSlot'");
    }

    
}
