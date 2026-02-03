package testmfds;

import mfds.MultiFuelDispenserSystem;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class MultiFuelDispenserSystemTest{
            MultiFuelDispenserSystem fuelDispenser = new MultiFuelDispenserSystem();

    @Test
    public void testFuelType(){
        assertEquals(MultiFuelDispenserSystem.getFuelType(1), "Petrol");
        assertEquals(fuelDispenser.getFuelType(2), "Diesel");
        assertEquals(fuelDispenser.getFuelType(3), "Kerosene");
        assertEquals(fuelDispenser.getFuelType(4), "Gas");
    }

    
    @Test
    public void testFuelPrice(){
        assertEquals(fuelDispenser.getFuelPricePerLiter(1), 650);
        assertEquals(fuelDispenser.getFuelPricePerLiter(2), 720);
        assertEquals(fuelDispenser.getFuelPricePerLiter(3), 550);
        assertEquals(fuelDispenser.getFuelPricePerLiter(4), 480);
    }
    

    @Test
    public void testGetFuelLiterByAmount(){  
        int amount = 1300;
        int petrolPrice = MultiFuelDispenserSystem.getFuelPricePerLiter(1); 
        String liters = fuelDispenser.getFuelLiterByAmount(amount, petrolPrice);
        assertEquals("2.0", liters); 
    }

    @Test
    public void testGetAmountByLiter() {
        int fuelType = 2; 
        double liters = 3.5;
        double amount = fuelDispenser.getAmountByLiter(fuelType, liters);
        assertEquals(2520.0, amount); 
    }

    @Test
    void testFractionalLiters(){  
        int fuelType = 3; 
        int amount = 825;
        int kerosenePrice = MultiFuelDispenserSystem.getFuelPricePerLiter(fuelType);
        String liters = fuelDispenser.getFuelLiterByAmount(amount, kerosenePrice);
        assertEquals("1.5", liters);
    }

    @Test
    void testDecimalAmountByLiter() {
        int fuelType = 4; 
        double liters = 2.25;
        double amount = fuelDispenser.getAmountByLiter(fuelType, liters);
        assertEquals(1080.0, amount); 
    }
}
