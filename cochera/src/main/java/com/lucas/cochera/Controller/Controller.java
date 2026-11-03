package com.lucas.cochera.Controller;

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

    public void startApp(){
        String adminPass = view.printWelcomeAndSetPassw();
		int numberOfFloors = view.printSetFloors();
        engine.setAdminPassword(adminPass);
		for(int i = 0; i< numberOfFloors; i++){
			int slotCant = view.setSlotsForFloor(i);
			engine.createFloor(slotCant);
		}
    }

    public void printMainMenu(){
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
        printMainMenu();
    }




}
