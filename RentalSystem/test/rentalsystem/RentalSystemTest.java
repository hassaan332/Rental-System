package rentalsystem;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class RentalSystemTest {
   
    RentalSystem system;
   
    @Before
    public void setUp() {
        system = new RentalSystem();
    }
   
    @Test
    public void testAddVehicle() {
        Vehicle vehicle = new Vehicle ("CRS1", "Honda", "Blue", "Ali");
        system.vehList.add(vehicle);
       
        assertEquals("CRS1", system.vehList.get(0).getRegNo());
        assertEquals("Blue", system.vehList.get(0).getColor());
        assertEquals("Ali", system.vehList.get(0).getOwnerName());
    }

   
    @Test
    public void testRentVehicle() {
        Vehicle vehicle = new Vehicle ("CRS2", "Toyota", "Black", "Sohaib");
        Customer customer = new Customer("Usman", "0331-3245891", "Islamabad");
       
        system.vehList.add(vehicle);
       
        vehicle.RentVehicle();
       
        system.assignCustomer(vehicle, customer);
       
        assertTrue(vehicle.isRented());
        assertEquals(customer, system.rentedVehicles.get(vehicle));
    }

    @Test
    public void testReturnVehicle() {
        Vehicle vehicle = new Vehicle ("CRS3", "Suzuki", "Red", "Awais");
        system.vehList.add(vehicle);
       
        vehicle.RentVehicle();
        vehicle.ReturnVehicle();
        assertFalse(vehicle.isRented());
    }


    @Test
    public void testShowVehicles() {
        Vehicle vehicle1 = new Vehicle ("CRS4", "Audi", "Black", "Sohaib");
        Vehicle vehicle2 = new Vehicle ("CRS5", "BMW", "Gray", "Umair");
       
        system.vehList.add(vehicle1);
        system.vehList.add(vehicle2);
       
        assertEquals(2, system.vehList.size());
    }
   
}
