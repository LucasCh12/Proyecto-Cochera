package com.lucas.cochera.View;

import java.util.ArrayList;

import com.lucas.cochera.Model.Floor;
import com.lucas.cochera.Model.Slot;

public class AllSlotFormat implements FormatType {

    @Override
    public String formatString(Floor floor) {
        int slotCant = floor.getSlotCant();
        int floorNumber = floor.getFloorNumber();
        ArrayList<Slot> slots = floor.getSlots();
        ArrayList<String> lines = new ArrayList<>();
        for(int i = 0; i< slotCant; i++){
            int currentSlotNumber = i+1;
            String slotStatus = slots.get(i).getStatus();
            if(slotStatus.equals("Ocupado")){
                String vehiclePlate = slots.get(i).getVehiclePlate();
                lines.add("| " + "Piso " + (floorNumber+1) + " | " + "Slot " + currentSlotNumber + " |" + slotStatus + " |" + vehiclePlate + " |");
            }
            else{
                lines.add("| "+  "Piso " + (floorNumber+1) + " | " + "Slot " + currentSlotNumber + " | " + slotStatus + " |");
            }
        }
        return String.join("\n", lines);
    }
    
}
