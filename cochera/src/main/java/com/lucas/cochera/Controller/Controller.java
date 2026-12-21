package com.lucas.cochera.Controller;

import java.util.ArrayList;
import java.util.InputMismatchException;

import com.lucas.cochera.ParkingEngine;
import com.lucas.cochera.Model.Slot;
import com.lucas.cochera.Model.Vehicle;
import com.lucas.cochera.View.AllSlotFormat;
import com.lucas.cochera.View.AvailableSlotFormat;
import com.lucas.cochera.View.FormatType;
import com.lucas.cochera.View.OccupiedSlotFormat;
import com.lucas.cochera.View.View;

public class Controller {
    public View view;
    public ParkingEngine engine;
    public FormatType formatType;

    public Controller(View view, ParkingEngine engine){
        this.view = view;
        this.engine = engine;
        formatType = new AllSlotFormat();
    }

    public void setFormatType(FormatType formatT){
        formatType = formatT;
    }

    public ParkingEngine getEngine(){
        return engine;
    }

    private void setAdminPassword(){
        String adminPass = view.printWelcomeAndSetPassw();
        engine.setAdminPassword(adminPass);
    }

    public void setNumberOfFloors(){
        boolean valid = false;
        int numberOfFloors = 0;
        while(!valid){
            try {
                numberOfFloors = view.printSetFloors();
                valid = true;
            } catch (InputMismatchException e) {
                view.printThrowMessage("Error: ingrese números únicamente.");
                view.clearInput();
            }
        }
        engine.setNumberOfFloors(numberOfFloors);
    }

    public void setSlotsInFloors(){
        int slotCant = 0;
        int numberOfFloors = engine.getNumberOfFloors();
		for(int i = 0; i< numberOfFloors; i++){
            boolean validSlot = false;
            while(!validSlot){
                try {
                    slotCant = view.setSlotsForFloor(i);
                    validSlot = true;
                } catch (InputMismatchException e) {
                    view.printThrowMessage("Error: ingrese números únicamente.");
                    view.clearInput();
                }
            }
            engine.createFloor(slotCant);
		}
    }

    public void startApp(){
        setAdminPassword();
        setNumberOfFloors();
        setSlotsInFloors();
        engine.setNormalUser();
    }

    public void run(){
        startApp();
        boolean run = true;
        while(run){
            view.cleanConsole();
            String slotsBlock = formatType.formatString(engine.getCurrentFloor());
            int commandNumber = view.printMainMenu(
                engine.getUserType(),
                engine.getCurrentFloorNumber(),
                slotsBlock
            );
            if(commandNumber == 0){
                run = false;
            }
            else{
                executeCommand(commandNumber);    
            }
        }
    }


    //El flujo de la funcion es ejecutar un comando, si tira error el engine cathchearlo, imprimir el error y seguir con la app normal.
    public void executeCommand(int commandNumber){
        switch (commandNumber) {
            case 1 -> addVehicle();
            case 2 -> removeVehicle();
            case 3 -> searchVehicle();
            case 4 -> showSlotData();
            case 5 -> setFormatType(new OccupiedSlotFormat()); 
            case 6 -> setFormatType(new AvailableSlotFormat());
            case 7 -> setFormatType(new AllSlotFormat());
            case 8 -> changeFloor();
            case 9 -> view.printThrowMessage(engine.getFloorsWithSlotAvalible());
            default -> view.printThrowMessage("Comando inválido");
        }
    }

    private void errorHandler(Exception e){
        view.cleanConsole();
        view.printThrowMessage("Error: " + e.getMessage());
        view.standBy();    
    }

    /**
     * Al presentar el caso de si el piso entero esta lleno o no para agregar, los dos flujos son distintos y la repeticion
     * de codigo en conseguir el vehiculo, slot, y horas es distinto por contexto semantico.
     */
    private void addVehicle(){ 
        try{
            if(!engine.isParkingFull()){
                if(engine.checkCurrentFloorFull()){
                    addVehicleCaseFull();
                }
                else{
                    addVehicleCaseNotFull();
                }
            }
            else{
                view.printThrowMessage("La cochera esta llena");
            }
        } catch (IllegalStateException| IndexOutOfBoundsException e) {
            errorHandler(e);
        }
    }

    private void addVehicleCaseFull(){
        view.printThrowMessage("El piso actual esta lleno, " + engine.getFloorsWithSlotAvalible() + "\n");

        int floorNumber = view.getFloorNumberToChange();
        String slotsBlock = formatType.formatString(engine.getFloor(floorNumber));

        view.printThrowMessage("\n");
        view.printFormatedSlots(slotsBlock);
        view.printThrowMessage("\n");

        Vehicle vehicle = view.printCommandOne();
        int slotNumber = view.getSlotNumber();
        int cantOfHours = view.getCantOfHours();

        engine.setVehicleInSlot(slotNumber, vehicle, cantOfHours, floorNumber);
    }

    private void addVehicleCaseNotFull(){
        Vehicle vehicle = view.printCommandOne();
        int slotNumber = view.getSlotNumber();
        int cantOfHours = view.getCantOfHours();

        engine.setVehicleInSlot(slotNumber, vehicle, cantOfHours);    
    }

    private void removeVehicle(){
        try {
            int slotNumber = view.getSlotNumber();
            engine.removeVehicleInSlot(slotNumber);
        } catch (IllegalStateException | IndexOutOfBoundsException e) {
            errorHandler(e);
        }    
    }

    private void searchVehicle(){
        try {
            String vehiclePlate = view.getVehiclePlate();
            ArrayList<Integer> location = engine.searchVehicle(vehiclePlate);
            int floorNumber = location.get(0);
            int slotNumber = location.get(1);
            view.cleanConsole();
            view.printVehicleLocation(floorNumber, slotNumber);
            view.standBy();
        } catch (IllegalStateException e){
            errorHandler(e);
        }
    }

    private void showSlotData(){
        try {
            int slotNumber = view.getSlotNumber();
            Slot data = engine.getSlot(slotNumber);
            view.cleanConsole();
            view.printSlotData(data);
            view.standBy();
        } catch (IllegalArgumentException | IndexOutOfBoundsException | IllegalStateException e) {
           errorHandler(e);
        }
    }

    private void changeFloor(){
        try {
            int floorNumber = view.getFloorNumberToChange();
            engine.changeFloor(floorNumber);    
        }
        catch (IndexOutOfBoundsException e){
            errorHandler(e);
        }
    }
    
}