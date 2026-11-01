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


}
