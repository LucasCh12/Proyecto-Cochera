package com.lucas.cochera;

import java.time.LocalDateTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.lucas.cochera.Model.ParkingEngine;
import com.lucas.cochera.Model.Vehicle;
import com.lucas.cochera.Model.VehicleType;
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

		Vehicle moto = new Vehicle("555-333", VehicleType.BIKE);
		LocalDateTime checkIn = LocalDateTime.of(2026, 10, 1, 10, 0, 0);
		LocalDateTime checkOut = LocalDateTime.of(2026,10,1,11,0,0);

	}

}
