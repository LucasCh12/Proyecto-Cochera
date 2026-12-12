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

    public void mainMenu(){
        view.cleanConsole();
        String slotsBlock = formatType.formatString(engine.getCurrentFloor());
        int commandNumber = view.printMainMenu(
            engine.getUserType(),
            engine.getCurrentFloorNumber(),
            slotsBlock
        );
        executeCommand(commandNumber);
    }


    //El flujo de la funcion es ejecutar un comando, si tira error el engine cathchearlo, imprimir el error y seguir con la app normal.
    public void executeCommand(int commandNumber){
        switch (commandNumber) {
            case 1:
                try {
                    Vehicle vehicle = view.printCommandOne();
                    int slotNumber = view.getSlotNumber();
                    int cantOfHours = view.getCantOfHours();
                    engine.setVehicleInSlot(slotNumber, vehicle, cantOfHours);
                } catch (IllegalStateException e) {
                    view.cleanConsole();
                    view.printThrowMessage("Error: " + e.getMessage());
                    view.standBy();
                } catch (IndexOutOfBoundsException e) {
                    view.cleanConsole();
                    view.printThrowMessage("Error: el slot no existe");
                    view.standBy();
                }
                break;
            case 2:
                try {
                    int slotNumber = view.getSlotNumber();
                    engine.removeVehicleInSlot(slotNumber);
                } catch (IllegalStateException e) {
                    view.cleanConsole();
                    view.printThrowMessage("Error: " + e.getMessage());
                    view.standBy();
                } catch (IndexOutOfBoundsException e) {
                    view.cleanConsole();
                    view.printThrowMessage("Error: el slot no existe");
                    view.standBy();
                }
                break;
            case 3:
                try {
                    String vehiclePlate = view.getVehiclePlate();
                    ArrayList<Integer> location = engine.searchVehicle(vehiclePlate);
                    int floorNumber = location.get(0);
                    int slotNumber = location.get(1);
                    view.cleanConsole();
                    view.printVehicleLocation(floorNumber, slotNumber);
                    view.standBy();
                } catch (IllegalStateException e){
                    view.cleanConsole();
                    view.printThrowMessage(e.getMessage());
                    view.standBy();
                }
                break;
            case 4:
                try {
                    int slotNumber = view.getSlotNumber();
                    Slot data = engine.getSlot(slotNumber);
                    if (!data.getOcuppied()) {
                        view.cleanConsole();
                        view.printThrowMessage("Error: No hay vehiculos en el slot");
                        view.standBy();
                    } else {
                        view.cleanConsole();
                        view.printSlotData(data);
                        view.standBy();
                    }
                } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
                    view.cleanConsole();
                    view.printThrowMessage("Error: el slot no existe.");
                    view.standBy();
                }
                break;
            case 5:
                setFormatType(new OccupiedSlotFormat());
                break;
            case 6:
                setFormatType(new AvailableSlotFormat());
                break;
            case 7:
                setFormatType(new AllSlotFormat());
                break;
            case 8:
                try{
                    int floorNumber = view.getFloorNumberToChange();
                    engine.changeFloor(floorNumber);
                } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
                    view.cleanConsole();
                    view.printThrowMessage("Error: el piso no existe.");
                    view.standBy();
                }
                break;
            default:
                break;
        }
        mainMenu();
    }

}
