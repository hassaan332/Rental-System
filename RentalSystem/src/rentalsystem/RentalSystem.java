/**
 * @author Muhammad Sohaib - 221807
 */
package rentalsystem;

import java.util.*;

public class RentalSystem {
       
        Scanner input = new Scanner(System.in);
    
        ArrayList<Vehicle> vehList = new ArrayList<>();
        
        Map<Vehicle, Customer> rentedVehicles = new HashMap<>();
        
        public void assignCustomer(Vehicle vehicle, Customer customer){
            rentedVehicles.put(vehicle, customer);
        }
        
        public void AddVehicle(){
            System.out.print(" Enter Vehicle Type: ");
            String t = input.nextLine();
            
            System.out.print("\n Enter Registration Number: ");
            String r = input.nextLine();
            
            System.out.print("\n Enter Model Number: ");
            String m = input.nextLine();
            
            System.out.print("\n Enter Color: ");
            String c = input.nextLine();
            
            System.out.print("\n Enter Owner Name: ");
            String On = input.nextLine();
            
            Vehicle vehicle;
            
            switch(t.toLowerCase()){
                case "car":
                    vehicle = new Car(r, m, c, On);
                    break;
                    
                case "truck":
                    vehicle = new Truck(r, m, c, On);
                    break;
                    
                case "SUV":
                    vehicle = new SUV(r, m, c, On);
                    break;
                    
                default: 
                    System.out.print("\n Invalid Type Entered!");
                    vehicle = new Car(r, m, c, On);
            }
            
            vehList.add(vehicle);
            System.out.print("\n Vehicle Added!! \n");
        }
        
        public void rentVehicle(){
            System.out.print("\n Enter Vehicle Registration number for Rent: ");
            String reg = input.nextLine();
            
            for (Vehicle v : vehList){
                if(v.getRegNo().equals(reg)){
                    if(!v.isRented){
                        System.out.print("\n Enter Customer Details: ");
                        
                        System.out.print("\n Enter Name: ");
                        String name = input.nextLine();
                        
                        System.out.print("\n Enter Contact Number: ");
                        String contact = input.nextLine();
                        
                        System.out.print("\n Enter Location: ");
                        String location = input.nextLine();
                        
                        Customer cus = new Customer (name, contact, location);
                        
                        v.RentVehicle();
                        assignCustomer(v, cus);
                        
                        System.out.print("\n Vehicle Rented to " + name + "! \n");
                    }
                    else{
                        System.out.print("\n Vehicle not Available! \n");
                    }
                    return;
                }  
            }
            System.out.print("\n Vehicle not Found! \n");
        }
        
        
        public void returnVehicle(){
            System.out.print("\n Enter Vehicle Number that returns: ");
            String returnReg = input.nextLine();
            
            for( Vehicle v : vehList){
                if (v.getRegNo().equals(returnReg)){
                    if (v.isRented){
                        v.ReturnVehicle();
                        System.out.print("\n Vehicle Returned! \n");
                    }
                    else{
                        System.out.print("\n Vehicle not Rented! \n");
                    }
                    return;
                }
            }
            System.out.print("\n Vehicle not Found! \n");
        }
        
        
        public void showVehicles(){
            if (vehList.isEmpty()){
                System.out.print("\n Vehicles Not Available \n");
            }
            else{
                for (Vehicle v : vehList){
                    System.out.print(v);
                }
            }
                
        }

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        RentalSystem r = new RentalSystem();
        
        while(true){
        
        System.out.print("\n|---------- Welcome to Car Rental System ----------|");
        System.out.print("\n Select Option: ");
        System.out.print("\n 1. Add Vehicle");
        System.out.print("\n 2. Rent Vehicle");
        System.out.print("\n 3. Return Vehicle");
        System.out.print("\n 4. Show All Vehicle");
        System.out.print("\n 5. Exit \n");
        
        int opt = input.nextInt();
        
        switch(opt){
            case 1:
                r.AddVehicle();
                break;
                
            case 2:
                r.rentVehicle();
                break;
                
            case 3:
                r.returnVehicle();
                break;
                
            case 4:
                r.showVehicles();
                break;
                
            case 5:
                System.exit(0);
                
            default: 
                System.out.print("\n Invalid number selected!");
        }
    }
     
    }
    
}
