package com.lucas.cochera;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.lucas.cochera.Model.ParkingEngine;
import com.lucas.cochera.View.View;

@SpringBootApplication
public class CocheraApplication {

	public static void main(String[] args) {
		SpringApplication.run(CocheraApplication.class, args);
		ParkingEngine engine;
		View view = new View();
		String adminPass = view.printWelcomeAndSetPassw();
		int numberOfFloors = view.printSetFloors();
		engine = new ParkingEngine(adminPass, numberOfFloors);
	}

}
