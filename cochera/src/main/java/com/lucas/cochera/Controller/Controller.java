package com.lucas.cochera.Controller;

import java.util.InputMismatchException;

import com.lucas.cochera.ParkingEngine;
import com.lucas.cochera.Model.Vehicle;
import com.lucas.cochera.View.View;

public class Controller {
    public View view;
    public ParkingEngine engine;

    public Controller(View view, ParkingEngine engine){
        this.view = view;
        this.engine = engine;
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
    }

    public void mainMenu(){
        view.cleanConsole();
        engine.setNormalUser();
        int commandNumber = view.printMainMenu(engine.getUserType(), engine.getCurrentFloorNumber(), engine.getSlotsInCurrentFloor());
        executeCommand(commandNumber);
    }

    public void executeCommand(int commandNumber){
        switch (commandNumber) {
            case 1:
                Vehicle vehicle = view.printCommandOne();
                int slotNumber = view.getSlotNumber();
                int cantOfHours = view.getCantOfHours();
                engine.setVehicleInSlot(slotNumber, vehicle,cantOfHours);
                break;
            case 2:
                slotNumber = view.getSlotNumber();
                engine.removeVehicleInSlot(slotNumber);
                break;
            case 3:
                slotNumber = view.getSlotNumber();
                String data = engine.getVehicleDataInSlot(slotNumber);
                view.printVehicleInSlotData(data);
                break;
            default:
               
                break;
        }
        mainMenu();
    }




}
