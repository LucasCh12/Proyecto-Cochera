package com.lucas.cochera.Controller;

import com.lucas.cochera.ParkingEngine;
import com.lucas.cochera.View.View;

public class Controller {
    public View view;
    public ParkingEngine engine;

    public Controller(View view, ParkingEngine engine){
        this.view = view;
        this.engine = engine;
    }

    public ParkingEngine startApp(){
        String adminPass = view.printWelcomeAndSetPassw();
		int numberOfFloors = view.printSetFloors();
        engine.setAdminPassword(adminPass);
		for(int i = 0; i< numberOfFloors; i++){
			int slotCant = view.setSlotsForFloor(i);
			engine.createFloor(slotCant);
		}
        return engine;
    }

    public void printMainMenu(){
        view.cleanConsole();
        engine.setNormalUser();
        int commandNumber = view.printMainMenu(engine.getUserType(), engine.getCurrentFloorNumber(), engine.getSlotsInCurrentFloor());
    }


}
