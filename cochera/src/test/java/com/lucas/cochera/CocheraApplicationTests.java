package com.lucas.cochera;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.InputMismatchException;

import org.easymock.EasyMock;


import com.lucas.cochera.Controller.Controller;
import com.lucas.cochera.Model.Floor;
import com.lucas.cochera.Model.Slot;
import com.lucas.cochera.Model.Vehicle;
import com.lucas.cochera.Model.VehicleType;
import com.lucas.cochera.View.View;

class CocheraApplicationTests {

    /**
     * Los test de controller en este caso, hay que analizar bien la logica del mismo.
     * Ya que el controller siempre vuelve a llamar al printMainMenu() generando un bucle infinito imposible
     * de replicar en los test con mock, por eso para probar un metodo bien habria que determinar y hacer que corte
     * asi no entra en esas llamadas recursivas.
     */

    @Test
    public void testCreateTwoFloorsTwoSlots() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String expectedSlotsBlock =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";

        // --- 1ra vuelta: formatSlots devuelve el bloque, printMainMenu devuelve 99 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock)).andReturn(99);

        // --- 2da vuelta: cortamos con excepción ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();

        try {
            controll.mainMenu();
            fail("Debió lanzar excepción para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 | Disponible |"));
    }

    @Test
    public void testChangeFloorCorrect() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String expectedSlotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";
            
        String expectedSlotsBlock2 =
            "| Piso 2 | Slot 1 | Disponible |\n" +
            "| Piso 2 | Slot 2 | Disponible |";

        view.cleanConsole(); EasyMock.expectLastCall(); 
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock1)).andReturn(8); 
        EasyMock.expect(view.getFloorNumberToChange()).andReturn(2);   
    

        // --- 1ra vuelta: formatSlots devuelve el bloque, printMainMenu devuelve 99 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 2, expectedSlotsBlock2)).andReturn(99);

        // --- 2da vuelta: cortamos con excepción ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 2, expectedSlotsBlock2))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();

        try {
            controll.mainMenu();
            fail("Debió lanzar excepción para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(2, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 2 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 2 | Slot 2 | Disponible |"));
    }

    @Test
    public void testChangeFloorWrongLower() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String expectedSlotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";

        view.cleanConsole(); EasyMock.expectLastCall(); 
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock1)).andReturn(8); 
        EasyMock.expect(view.getFloorNumberToChange()).andReturn(0);
        view.cleanConsole(); EasyMock.expectLastCall();
        view.printThrowMessage("Error: el piso no existe.");
        EasyMock.expectLastCall();
        view.standBy();
        EasyMock.expectLastCall();   
    

        // --- 1ra vuelta: formatSlots devuelve el bloque, printMainMenu devuelve 99 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock1)).andReturn(99);

        // --- 2da vuelta: cortamos con excepción ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock1))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();

        try {
            controll.mainMenu();
            fail("Debió lanzar excepción para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 | Disponible |"));
    }

    @Test
    public void testChangeFloorWrongHigher() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String expectedSlotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";

        view.cleanConsole(); EasyMock.expectLastCall(); 
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock1)).andReturn(8); 
        EasyMock.expect(view.getFloorNumberToChange()).andReturn(3);
        view.cleanConsole(); EasyMock.expectLastCall();
        view.printThrowMessage("Error: el piso no existe.");
        EasyMock.expectLastCall();
        view.standBy();
        EasyMock.expectLastCall();   
    

        // --- 1ra vuelta: formatSlots devuelve el bloque, printMainMenu devuelve 99 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock1)).andReturn(99);

        // --- 2da vuelta: cortamos con excepción ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock1))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();

        try {
            controll.mainMenu();
            fail("Debió lanzar excepción para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 | Disponible |"));
    }
    
    @Test
    public void testCreateTwoFloorsTwoSlotsAndAdd() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        // --- printMainMenu() ---
        view.cleanConsole();
        EasyMock.expectLastCall();
        
        String expectedSlotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock1)).andReturn(1);

        Vehicle vehicle = new Vehicle("aaa 111", VehicleType.BIKE);

        EasyMock.expect(view.printCommandOne()).andReturn(vehicle);
        EasyMock.expect(view.getSlotNumber()).andReturn(2);
        EasyMock.expect(view.getCantOfHours()).andReturn(3);

        String expectedSlotsBlock2 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 |Ocupado |aaa 111 |";
        // Segunda vuelta: cortamos la recursión con excepción
        view.cleanConsole();
        EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock2)).andReturn(99);
        
        view.cleanConsole();
        EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock2))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();
        try {
            controll.mainMenu();
            fail("Debió lanzar excepción para cortar la recursión");
        } catch (RuntimeException e) {
            //nada
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 |Ocupado |aaa 111 |"));
    }
    
    @Test
    public void testPrintVehicleDataInSlot() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String expectedSlotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";
        String expectedSlotsBlock2 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 |Ocupado |aaa 111 |";

        // --- Vuelta 1: agregar aaa 111 en slot 2 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock1)).andReturn(1);
        EasyMock.expect(view.printCommandOne()).andReturn(new Vehicle("aaa 111", VehicleType.BIKE));
        EasyMock.expect(view.getSlotNumber()).andReturn(2);
        EasyMock.expect(view.getCantOfHours()).andReturn(3);

        // --- Vuelta 2: consultar datos del slot 2 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock2)).andReturn(4);
        EasyMock.expect(view.getSlotNumber()).andReturn(2);

        view.cleanConsole(); EasyMock.expectLastCall();
        view.printSlotData(EasyMock.anyObject(Slot.class));     // ← solo este, NO formatSlotData
        EasyMock.expectLastCall();

        view.standBy(); EasyMock.expectLastCall();

        // --- Vuelta 3: cortamos ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock2))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();
        try {
            controll.mainMenu();
            fail("Debió lanzar excepción para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());

        // Verificar el formato del bloque de slots
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 |Ocupado |aaa 111 |"));

        // Verificar el formato de los datos del slot 2 (lo que el test promete)
        Slot slot2 = engine.getSlot(2);
        String data = realView.formatSlotData(slot2);
        assertTrue(data.contains("aaa 111"));
        assertTrue(data.contains("Datos del Vehiculo"));
        assertTrue(data.contains("Hora de ingreso"));
    }

    @Test
    public void testPrintVehicleDataInWrongSlot() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String expectedSlotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";
        String expectedSlotsBlock2 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 |Ocupado |aaa 111 |";

        // --- Vuelta 1: agregar aaa 111 en slot 2 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock1)).andReturn(1);
        EasyMock.expect(view.printCommandOne()).andReturn(new Vehicle("aaa 111", VehicleType.BIKE));
        EasyMock.expect(view.getSlotNumber()).andReturn(2);
        EasyMock.expect(view.getCantOfHours()).andReturn(3);

        // --- Vuelta 2: consultar datos del slot 2 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock2)).andReturn(4);
        EasyMock.expect(view.getSlotNumber()).andReturn(3);
        view.cleanConsole(); EasyMock.expectLastCall();
        view.printThrowMessage("Error: el slot no existe.");
        EasyMock.expectLastCall();
        view.standBy();
        EasyMock.expectLastCall();
        // --- 3ra vuelta: el catch NO corta, así que vuelve al menú. Cortamos acá. ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock2))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();
        try {
            controll.mainMenu();
            fail("Debió lanzar RuntimeException para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 |Ocupado |aaa 111 |"));
    
    }

    @Test
    public void testPrintVehicleDataInEmptySlot() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String slotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";
        String slotsBlock2 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 |Ocupado |aaa 111 |";

        // --- Vuelta 1: agregar aaa 111 en slot 2 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1)).andReturn(1);
        EasyMock.expect(view.printCommandOne()).andReturn(new Vehicle("aaa 111", VehicleType.BIKE));
        EasyMock.expect(view.getSlotNumber()).andReturn(2);
        EasyMock.expect(view.getCantOfHours()).andReturn(3);

        // --- Vuelta 2: consultar slot 1 (VACÍO) → rama de error ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock2)).andReturn(4);
        EasyMock.expect(view.getSlotNumber()).andReturn(1);   // slot 1 (vacío)
        view.cleanConsole(); EasyMock.expectLastCall();
        view.printThrowMessage("Error: No hay vehiculos en el slot");
        EasyMock.expectLastCall();
        view.standBy();
        EasyMock.expectLastCall();
        // --- Vuelta 3: el catch NO corta → vuelve al menú. Cortamos acá. ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock2))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();
        try {
            controll.mainMenu();
            fail("Debió lanzar RuntimeException para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 |Ocupado |aaa 111 |"));
    }
    @Test
    public void testCreateTwoFloorsTwoSlotsAndAddAndRemove() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        // --- printMainMenu() ---
        view.cleanConsole();
        EasyMock.expectLastCall();
        
        String expectedSlotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock1)).andReturn(1);

        Vehicle vehicle = new Vehicle("aaa 111", VehicleType.BIKE);

        EasyMock.expect(view.printCommandOne()).andReturn(vehicle);
        EasyMock.expect(view.getSlotNumber()).andReturn(2);
        EasyMock.expect(view.getCantOfHours()).andReturn(3);

        String expectedSlotsBlock2 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 |Ocupado |aaa 111 |";
        // Segunda vuelta: cortamos la recursión con excepción
        view.cleanConsole();
        EasyMock.expectLastCall();
        
        // Tercera vuelta: borramos el vehiculo ingresado.

        String expectedSlotsBlock3 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock2)).andReturn(2);
        EasyMock.expect(view.getSlotNumber()).andReturn(2);
        view.cleanConsole();
        EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock3)).andReturn(99);
        
        view.cleanConsole();
        EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, expectedSlotsBlock3))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();
        try {
            controll.mainMenu();
            fail("Debió lanzar excepción para cortar la recursión");
        } catch (RuntimeException e) {
            //nada
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 | Disponible |"));
    }

    @Test
    public void testCreateTwoFloorsTwoSlotsAndAddTwiceInSameSlot() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String slotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";
        String slotsBlock2 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 |Ocupado |aaa 111 |";

        // --- 1ra vuelta: add aaa 111 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1)).andReturn(1);
        EasyMock.expect(view.printCommandOne()).andReturn(new Vehicle("aaa 111", VehicleType.BIKE));
        EasyMock.expect(view.getSlotNumber()).andReturn(2);
        EasyMock.expect(view.getCantOfHours()).andReturn(3);

        // --- 2da vuelta: intento agregar aaa 122 al mismo slot (falla) ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock2)).andReturn(1);
        EasyMock.expect(view.printCommandOne()).andReturn(new Vehicle("aaa 122", VehicleType.BIKE));
        EasyMock.expect(view.getSlotNumber()).andReturn(2);
        EasyMock.expect(view.getCantOfHours()).andReturn(3);

        // el catch atrapa la excepción y muestra el mensaje
        view.cleanConsole(); EasyMock.expectLastCall();
        view.printThrowMessage("Error: Slot ya ocupado");
        EasyMock.expectLastCall();
        view.standBy();
        EasyMock.expectLastCall();
        // --- 3ra vuelta: el catch NO corta, así que vuelve al menú. Cortamos acá. ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock2))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();
        try {
            controll.mainMenu();
            fail("Debió lanzar RuntimeException para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 |Ocupado |aaa 111 |"));
    }

    @Test
    public void testCreateTwoFloorsTwoSlotsAndAddInWrongSlotNumberHigher() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String slotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";

        // --- 1ra vuelta: add aaa 111 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1)).andReturn(1);
        EasyMock.expect(view.printCommandOne()).andReturn(new Vehicle("aaa 111", VehicleType.BIKE));
        EasyMock.expect(view.getSlotNumber()).andReturn(4);
        EasyMock.expect(view.getCantOfHours()).andReturn(3);
        view.cleanConsole(); EasyMock.expectLastCall();
        // el catch atrapa la excepción y muestra el mensaje
        view.printThrowMessage("Error: el slot no existe");
        EasyMock.expectLastCall();

        view.standBy();
        EasyMock.expectLastCall();

        // --- 3ra vuelta: el catch NO corta, así que vuelve al menú. Cortamos acá. ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();
        try {
            controll.mainMenu();
            fail("Debió lanzar RuntimeException para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 | Disponible |"));
    }

    @Test
    public void testCreateTwoFloorsTwoSlotsAndAddInWrongSlotNumberZero() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String slotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";

        // --- 1ra vuelta: add aaa 111 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1)).andReturn(1);
        EasyMock.expect(view.printCommandOne()).andReturn(new Vehicle("aaa 111", VehicleType.BIKE));
        EasyMock.expect(view.getSlotNumber()).andReturn(0);
        EasyMock.expect(view.getCantOfHours()).andReturn(3);

        // el catch atrapa la excepción y muestra el mensaje
        view.cleanConsole(); EasyMock.expectLastCall();
        view.printThrowMessage("Error: el slot no existe");
        EasyMock.expectLastCall();
        view.standBy(); EasyMock.expectLastCall();
        // --- 3ra vuelta: el catch NO corta, así que vuelve al menú. Cortamos acá. ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();
        try {
            controll.mainMenu();
            fail("Debió lanzar RuntimeException para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 | Disponible |"));
    }

    @Test
    public void testCreateTwoFloorsTwoSlotsAndAddInWrongSlotNumberLower() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String slotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";

        // --- 1ra vuelta: add aaa 111 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1)).andReturn(1);
        EasyMock.expect(view.printCommandOne()).andReturn(new Vehicle("aaa 111", VehicleType.BIKE));
        EasyMock.expect(view.getSlotNumber()).andReturn(-1);
        EasyMock.expect(view.getCantOfHours()).andReturn(3);

        // el catch atrapa la excepción y muestra el mensaje
        view.cleanConsole(); EasyMock.expectLastCall();
        view.printThrowMessage("Error: el slot no existe");
        EasyMock.expectLastCall();
        view.standBy(); EasyMock.expectLastCall();
        // --- 3ra vuelta: el catch NO corta, así que vuelve al menú. Cortamos acá. ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();
        try {
            controll.mainMenu();
            fail("Debió lanzar RuntimeException para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 | Disponible |"));
    }

    @Test
    public void testCreateTwoFloorsTwoSlotsAndAddIncorrectHourZero() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String slotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";

        // --- 1ra vuelta: add aaa 111 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1)).andReturn(1);
        EasyMock.expect(view.printCommandOne()).andReturn(new Vehicle("aaa 111", VehicleType.BIKE));
        EasyMock.expect(view.getSlotNumber()).andReturn(2);
        EasyMock.expect(view.getCantOfHours()).andReturn(0);
        
        // el catch atrapa la excepción y muestra el mensaje
        view.cleanConsole(); EasyMock.expectLastCall();
        view.printThrowMessage("Error: Cantidad de horas incorrecta");
        EasyMock.expectLastCall();
        view.standBy(); EasyMock.expectLastCall();

        // --- 3ra vuelta: el catch NO corta, así que vuelve al menú. Cortamos acá. ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();
        try {
            controll.mainMenu();
            fail("Debió lanzar RuntimeException para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 | Disponible |"));
    }

    @Test
    public void testCreateTwoFloorsTwoSlotsAndAddIncorrectHourLower() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String slotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";

        // --- 1ra vuelta: add aaa 111 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1)).andReturn(1);
        EasyMock.expect(view.printCommandOne()).andReturn(new Vehicle("aaa 111", VehicleType.BIKE));
        EasyMock.expect(view.getSlotNumber()).andReturn(2);
        EasyMock.expect(view.getCantOfHours()).andReturn(-1);

        // el catch atrapa la excepción y muestra el mensaje
        view.cleanConsole(); EasyMock.expectLastCall();
        view.printThrowMessage("Error: Cantidad de horas incorrecta");
        EasyMock.expectLastCall();
        view.standBy();
        EasyMock.expectLastCall();

        // --- 3ra vuelta: el catch NO corta, así que vuelve al menú. Cortamos acá. ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();
        try {
            controll.mainMenu();
            fail("Debió lanzar RuntimeException para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 | Disponible |"));
    }

    @Test
    public void testCreateTwoFloorsTwoSlotsAndAddAndRemoveEmptySlot() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String slotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";
        String slotsBlock2 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 |Ocupado |aaa 111 |";

        // --- Vuelta 1: agregar aaa 111 en slot 2 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1)).andReturn(1);
        EasyMock.expect(view.printCommandOne()).andReturn(new Vehicle("aaa 111", VehicleType.BIKE));
        EasyMock.expect(view.getSlotNumber()).andReturn(2);
        EasyMock.expect(view.getCantOfHours()).andReturn(3);

        // --- Vuelta 2: intentar borrar slot 1 (vacío) → falla ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock2)).andReturn(2);
        EasyMock.expect(view.getSlotNumber()).andReturn(1);
        view.cleanConsole(); EasyMock.expectLastCall();
        view.printThrowMessage("Error: Slot sin auto para borrar");
        EasyMock.expectLastCall();
        view.standBy();
        EasyMock.expectLastCall();

        // --- Vuelta 3: el catch NO corta → vuelve al menú. Cortamos acá. ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock2))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();
        try {
            controll.mainMenu();
            fail("Debió lanzar RuntimeException para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 |Ocupado |aaa 111 |"));
    }

    @Test
    public void testCreateTwoFloorsTwoSlotsAndAddAndRemoveLowSlot() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String slotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";
        String slotsBlock2 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 |Ocupado |aaa 111 |";

        // --- Vuelta 1: agregar aaa 111 en slot 2 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1)).andReturn(1);
        EasyMock.expect(view.printCommandOne()).andReturn(new Vehicle("aaa 111", VehicleType.BIKE));
        EasyMock.expect(view.getSlotNumber()).andReturn(2);
        EasyMock.expect(view.getCantOfHours()).andReturn(3);

        // --- Vuelta 2: intentar borrar slot 1 (vacío) → falla ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock2)).andReturn(2);
        EasyMock.expect(view.getSlotNumber()).andReturn(-1);
        view.cleanConsole(); EasyMock.expectLastCall();
        view.printThrowMessage("Error: el slot no existe");
        EasyMock.expectLastCall();
        view.standBy();
        EasyMock.expectLastCall();

        // --- Vuelta 3: el catch NO corta → vuelve al menú. Cortamos acá. ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock2))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();
        try {
            controll.mainMenu();
            fail("Debió lanzar RuntimeException para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 |Ocupado |aaa 111 |"));
    }

    @Test
    public void testCreateTwoFloorsTwoSlotsAndAddAndRemoveHighSlot() {
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        // --- startApp() ---
        EasyMock.expect(view.printWelcomeAndSetPassw()).andReturn("lucas");
        EasyMock.expect(view.printSetFloors()).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(0)).andReturn(2);
        EasyMock.expect(view.setSlotsForFloor(1)).andReturn(2);

        String slotsBlock1 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 | Disponible |";
        String slotsBlock2 =
            "| Piso 1 | Slot 1 | Disponible |\n" +
            "| Piso 1 | Slot 2 |Ocupado |aaa 111 |";

        // --- Vuelta 1: agregar aaa 111 en slot 2 ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock1)).andReturn(1);
        EasyMock.expect(view.printCommandOne()).andReturn(new Vehicle("aaa 111", VehicleType.BIKE));
        EasyMock.expect(view.getSlotNumber()).andReturn(2);
        EasyMock.expect(view.getCantOfHours()).andReturn(3);

        // --- Vuelta 2: intentar borrar slot 1 (vacío) → falla ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock2)).andReturn(2);
        EasyMock.expect(view.getSlotNumber()).andReturn(4);
        view.cleanConsole(); EasyMock.expectLastCall();
        view.printThrowMessage("Error: el slot no existe");
        EasyMock.expectLastCall();
        view.standBy();
        EasyMock.expectLastCall();
        // --- Vuelta 3: el catch NO corta → vuelve al menú. Cortamos acá. ---
        view.cleanConsole(); EasyMock.expectLastCall();
        EasyMock.expect(view.printMainMenu("NORMAL", 1, slotsBlock2))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        controll.startApp();
        try {
            controll.mainMenu();
            fail("Debió lanzar RuntimeException para cortar la recursión");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        assertEquals(1, engine.getCurrentFloorNumber());
        View realView = new View();
        String slots = realView.formatSlots(engine.getCurrentFloor());
        assertTrue(slots.contains("| Piso 1 | Slot 1 | Disponible |"));
        assertTrue(slots.contains("| Piso 1 | Slot 2 |Ocupado |aaa 111 |"));
    }

    @Test
    public void testFailInputInFloorNumber(){
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        EasyMock.expect(view.printSetFloors())
                .andThrow(new InputMismatchException());
       
        view.printThrowMessage("Error: ingrese números únicamente.");

        EasyMock.expectLastCall();
        view.clearInput();
        EasyMock.expectLastCall();

        // segunda vuelta: cortamos el loop con una excepción que NO sea InputMismatchException
        EasyMock.expect(view.printSetFloors())
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        try {
            controll.setNumberOfFloors();   
            fail("Debió cortar con la excepción");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);
    }

   @Test
    public void testFailSlotNumber(){
        ParkingEngine engine = new ParkingEngine();
        View view = EasyMock.createMock(View.class);

        EasyMock.expect(view.setSlotsForFloor(0))
            .andThrow(new InputMismatchException());
        view.printThrowMessage("Error: ingrese números únicamente.");
        EasyMock.expectLastCall();
        view.clearInput();
        EasyMock.expectLastCall();

        // segunda vuelta: cortamos el loop con una excepción que NO sea InputMismatchException
        EasyMock.expect(view.setSlotsForFloor(0))
                .andThrow(new RuntimeException("STOP_TEST"));

        EasyMock.replay(view);

        Controller controll = new Controller(view, engine);
        engine.setAdminPassword("lucas");
        engine.setNumberOfFloors(2);

        try {
            controll.setSlotsInFloors();
            fail("Debió cortar con la excepción");
        } catch (RuntimeException e) {
            // ok
        }

        EasyMock.verify(view);

        /**
         * Cuando testeas un método en aislamiento (como setSlotsInFloors()), solo mockeás lo que ese método consume. 
         * printWelcomeAndSetPassw() y printSetFloors() los consume startApp(), así que no van acá. 
         * Si los dejás, verify los reclama.
         */


    }
}
