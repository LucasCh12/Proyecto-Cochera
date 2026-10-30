package com.lucas.cochera.View;
import java.util.Scanner;

public class View {
    private Scanner scanner;

    public View(){
        this.scanner = new Scanner(System.in);
    }
    public String printWelcomeAndSetPassw(){
        System.out.println("Bienvenido a la aplicacion de cochera!!!, ingrese una contraseña para usar como administrador: ");
        String adminPassw = scanner.nextLine();
        return adminPassw;
    }

    public int printSetFloors(){
        System.out.println("Ingrese la cantidad de pisos de la cochera: ");
        int cantFloors = scanner.nextInt();
        scanner.nextLine(); 
        return cantFloors;
    }

    public int setSlotsForFloor(int floorNumber){
        System.out.println("Ingrese la cantidad de lugares para el piso" + floorNumber + ": ");
        int cantSlots = scanner.nextInt();
        scanner.nextLine(); 
        return cantSlots;
    }

    
}
