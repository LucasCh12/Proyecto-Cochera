package com.lucas.cochera;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.lucas.cochera.Controller.Controller;

import com.lucas.cochera.View.View;

@SpringBootApplication
public class CocheraApplication {

	public static void main(String[] args) {
		SpringApplication.run(CocheraApplication.class, args);
		ParkingEngine engine = new ParkingEngine();
		View view = new View();
		
		Controller controll =  new Controller(view, engine);
		controll.startApp();
		controll.printMainMenu();
		
	}

}
