/**
 * @author Muhammad Sohaib - 221807
 */
package rentalsystem;

public class Vehicle {
    String RegistrationNo;
    String Model;
    String color;
    String ownerName;
    Boolean isRented;
    
    public Vehicle(String RegNo, String mod, String color, String ownername ){
        this.RegistrationNo = RegNo;
        this.Model = mod;
        this.color = color;
        this.ownerName = ownername;
        this.isRented = false;
    }
    
    public String getRegNo(){
        return RegistrationNo;
    }
    
    public String getModel(){
        return Model;
    }
    
    public String getColor(){
        return color;
    }
    
    public String getOwnerName(){
        return ownerName;
    }
    
    public boolean isRented(){
        return isRented;
    }
    
    public void RentVehicle(){
        isRented = true;
    }
    
    public void ReturnVehicle(){
        isRented = false;
    }
    
    public String toString(){
        return " Registration # " + RegistrationNo + "\n Model: " + Model + "\n Color: " + color + "\n Owner Name: " + ownerName + "\n Rented: " + isRented;
    }
        
}
