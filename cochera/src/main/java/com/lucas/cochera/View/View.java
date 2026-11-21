package com.lucas.cochera.View;
import java.util.Scanner;

import com.lucas.cochera.Model.Vehicle;
import com.lucas.cochera.Model.VehicleType;

public class View {
    private Scanner scanner;

    public View(){
        this.scanner = new Scanner(System.in);
    }
    
    public String printWelcomeAndSetPassw(){
        System.out.print("Bienvenido a la aplicacion de cochera!!!, ingrese una contraseña para usar como administrador: ");
        String adminPassw = scanner.nextLine();
        return adminPassw;
    }

    public int printSetFloors(){
        System.out.print("Ingrese la cantidad de pisos de la cochera: ");
        int cantFloors = scanner.nextInt();
        scanner.nextLine(); 
        return cantFloors;
    }

    public int getFloorNumber(){
        System.out.print("Ingrese el piso: ");
        int floorNumber = scanner.nextInt();
        scanner.nextLine(); 
        return floorNumber;
    }

    public void clearInput(){
        scanner.nextLine();
    }

    public int setSlotsForFloor(int floorNumber){
        floorNumber++;
        System.out.print("Ingrese la cantidad de lugares para el piso " + floorNumber + ": ");
        int cantSlots = scanner.nextInt();
        scanner.nextLine(); 
        return cantSlots;
    }

    public void cleanConsole() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    public int printMainMenu(String userType, int currentFloor, String slotsInFloor){
        System.out.println("=============================");
        System.out.println("Tipo de Usuario: " + userType);
        System.out.println("=============================");
        System.out.println("Piso actual: " + currentFloor);
        System.out.println("=============================");
        System.out.println(slotsInFloor);
        System.out.println("=============================");
        System.out.println("Comandos: \n");
        System.out.println("1: Ingresar un auto");
        System.out.println("2: Eliminar un auto");
        System.out.println("3: Obtener datos de un vehiculo del piso");
        System.out.println("4: Listar solamente los slots ocupados del piso");
        System.out.println("5: Listar solamente los slots disponibles del piso");
        System.out.println("6: Cambiar piso");
        System.out.println("7: Cambiar tipo de Usuario");
        System.out.println("=============================");
        System.out.print("Ingrese el numero de comando para utilizar: ");
        int commandNumber = scanner.nextInt();
        scanner.nextLine(); 
        return commandNumber;
    }

    public Vehicle printCommandOne(){
        System.out.print("Ingrese tipo de Vehiculo: ");
        String vehicleType = scanner.nextLine();
        VehicleType vehicleT;

        switch (vehicleType) {
            case "Moto":
                vehicleT = VehicleType.BIKE;
                break;
            case "Auto":
                vehicleT = VehicleType.CAR;
                break;
            case "Camioneta":
                vehicleT = VehicleType.TRUCK;
                break;
            default:
                vehicleT = null;
                break;
        }

        System.out.print("Ingrese matricula del Vehiculo: ");
        String vehiclePlate = scanner.nextLine();
        Vehicle vehicleToAdd = new Vehicle(vehiclePlate, vehicleT);
        return vehicleToAdd;
    }

    public int getCantOfHours(){
        System.out.print("Ingrese la cantidad de horas que se quedara el vehiculo: ");
        int cantOfHours = scanner.nextInt();
        scanner.nextLine(); 
        return cantOfHours;
    }

    public void standBy(){
        System.out.print("Ingrese cualquier numero para volver al menu principal: ");
        int standBy = scanner.nextInt();
        scanner.nextLine();
    }

    public int getSlotNumber(){
        System.out.print("Ingrese numero de slot: ");
        int slotNumber = scanner.nextInt();
        scanner.nextLine(); 
        return slotNumber;
    }   

    public void printVehicleInSlotData(String data){
        System.out.println(data);
    }

    public void printThrowMessage(String msg){
        System.out.println(msg);
    }

    
}
