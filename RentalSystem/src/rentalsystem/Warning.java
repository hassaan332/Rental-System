/**
 * @author Muhammad Sohaib - 221807
 */
package rentalsystem;

import java.time.*;

public class Warning {
    Vehicle vehicle;
    LocalDate dueDate;
    
    public Warning(Vehicle veh, LocalDate duedate){
        this.vehicle = veh;
        this.dueDate = duedate;
    }
    
    boolean isOverDue(LocalDate returnDate){
        return returnDate.isAfter(dueDate);
    }
    
    Vehicle getVehicle(){
        return vehicle;
    }
}
