package com.lucas.cochera.View;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

import com.lucas.cochera.Model.Floor;
import com.lucas.cochera.Model.Slot;
import com.lucas.cochera.Model.Ticket;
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

    public int getFloorNumberToChange(){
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

    public int printMainMenu(String userType, int currentFloorNumber, String slotsBlock){
        System.out.println("=============================");
        System.out.println("Tipo de Usuario: " + userType);
        System.out.println("=============================");
        System.out.println("Piso actual: " + currentFloorNumber);
        System.out.println("=============================");
        System.out.println(slotsBlock);
        System.out.println("=============================");
        System.out.println("Comandos: \n");
        System.out.println("1: Ingresar un vehiculo");
        System.out.println("2: Eliminar un vehiculo");
        System.out.println("3: Buscar un vehiculo");
        System.out.println("4: Obtener datos de un vehiculo del piso");
        System.out.println("5: Listar solamente los slots ocupados del piso");
        System.out.println("6: Listar solamente los slots disponibles del piso");
        System.out.println("7: Listar todos los slots del piso");
        System.out.println("8: Ver registro de tickets en slot");
        System.out.println("9: Cambiar piso");
        System.out.println("10: Cambiar tipo de Usuario");
        System.out.println("=============================");
        System.out.print("Ingrese el numero de comando para utilizar: ");
        int commandNumber = scanner.nextInt();
        scanner.nextLine();
        return commandNumber;
    }

    public String getVehiclePlate(){
        System.out.print("Ingrese la matricula del auto a buscar: ");
        String out = scanner.nextLine();
        return out;
    }

    public void printSlots(String slotsBlocks){ System.out.println(slotsBlocks);}

     public String formatSlots(Floor floor){
        String out = "";
        int slotCant = floor.getSlotCant();
        int floorNumber = floor.getFloorNumber();
        ArrayList<Slot> slots = floor.getSlots();
        for(int i = 0; i< slotCant; i++){
            int currentSlotNumber = i+1;
            String slotStatus = slots.get(i).getStatus();
            if(slotStatus.equals("Ocupado")){
                String vehiclePlate = slots.get(i).getVehiclePlate();
                out += "| " + "Piso " + (floorNumber+1) + " | " + "Slot " + currentSlotNumber + " |" + slotStatus + " |" + vehiclePlate + " |";
            }
            else{
                out += "| "+  "Piso " + (floorNumber+1) + " | " + "Slot " + currentSlotNumber + " | " + slotStatus + " |";
            }
            if(i < slotCant -1) out += "\n";
        }
        return out;
    }

    public void printVehicleLocation(int floorN, int slotN){
        
        System.out.println("El vehiculo esta en el piso: " + floorN + " en el slot: " + slotN);
    }

    public String formatOnlySlotsAvalible(Floor floor){
       String out = "";
       int slotCant = floor.getSlotCant();
       int floorNumber = floor.getFloorNumber();
       ArrayList<Slot> slots = floor.getSlots();
       for(int i = 0; i< slotCant; i++){
           int currentSlotNumber = i+1;
           String slotStatus = slots.get(i).getStatus();
           if(!slotStatus.equals("Ocupado")){
               out += "| "+  "Piso "
               + (floorNumber+1) + " | "
               + "Slot " + currentSlotNumber + " | "
               + slotStatus + " |";
           }
           if(i < slotCant -1) out += "\n";
       }
       return out;
   }

   public String formatOnlySlotsOcuppied(Floor floor){
      String out = "";
      int slotCant = floor.getSlotCant();
      int floorNumber = floor.getFloorNumber();
      ArrayList<Slot> slots = floor.getSlots();
      for(int i = 0; i< slotCant; i++){
          int currentSlotNumber = i+1;
          String slotStatus = slots.get(i).getStatus();
          if(slotStatus.equals("Ocupado")){
              String vehiclePlate = slots.get(i).getVehiclePlate();
              out += "| " + "Piso " + (floorNumber+1) + " | " + "Slot " + currentSlotNumber + " |" + slotStatus + " |" + vehiclePlate + " |";
          }
          if(i < slotCant -1) out += "\n";
      }
      return out;
  }

    public String formatSlotData(Slot slot){
        Vehicle vehicleInSlot = slot.getVehicle();
        LocalDateTime checkIn = slot.getCheckIn();
        LocalDateTime checkOut = slot.getCheckOut();
        String out = "=============================" + "\n";
        out += "Datos del Vehiculo" + "\n";
        out += "=============================" + "\n";

        if(vehicleInSlot == null || checkIn == null || checkOut == null){
            out += "Slot sin vehiculo asignado" + "\n";
            out += "=============================" + "\n";
            return out;
        }

        out += vehicleInSlot.toString() + "\n";
        out += "Hora de ingreso del vehiculo: " + checkIn.toLocalTime().format(HORA_FORMAT) + "\n";
        out += "Hora prevista del egreso del vehiculo: " + checkOut.toLocalTime().format(HORA_FORMAT) + "\n";
        if(slot.hasExtraCharge()){
            out += "Cuenta con cargo extra" + "\n";
        }
        else{
            out += "No cuenta con cargo extra" + "\n";
        }
        out += "=============================" + "\n";
        return out;
    }

    private static final DateTimeFormatter HORA_FORMAT =
            DateTimeFormatter.ofPattern("HH:mm");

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

    public String formatTicket(Ticket slotTicket){
        String out = "=============================" + "\n";
        out += "Datos del Ticket" + "\n";
        out += "=============================" + "\n";
        out += "Tipo de Vehiculo: " + slotTicket.getVehicleTypeString() + "\n";
        out += "Matricula del Vehiculo: " + slotTicket.getVehiclePlate() + "\n";
        out += "Hora de ingreso del vehiculo: " + slotTicket.getCheckIn().toLocalTime().format(HORA_FORMAT) + "\n";
        out += "Hora de egreso del vehiculo: " + slotTicket.getCheckOut().toLocalTime().format(HORA_FORMAT) + "\n";
        out += "Cargo total: " + slotTicket.getTotalFee() + "\n";
        out += "=============================" + "\n";
        return out;
    }

    public int getCantOfHours(){
        System.out.print("Ingrese la cantidad de horas que se quedara el vehiculo: ");
        int cantOfHours = scanner.nextInt();
        scanner.nextLine();
        return cantOfHours;
    }

    public void printSlotData(Slot slot) {
        System.out.println(formatSlotData(slot));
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
    

    public void printFormatedSlots(String slots){
        System.out.println(slots);
    }

    public void printVehicleInSlotData(String data){
        System.out.println(data);
    }

    public void printThrowMessage(String msg){
        System.out.println(msg);
    }


}
