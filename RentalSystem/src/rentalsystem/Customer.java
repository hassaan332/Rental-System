/**
 * @author Muhammad Sohaib - 221807
 */
package rentalsystem;

public class Customer {
    String Name;
    String ContactNumber;
    String Location;
    
    public Customer (String name, String contactnumber, String location){
        this.Name = name;
        this.ContactNumber = contactnumber;
        this.Location = location;
    }
    
    public String toString(){
        return "\n Name : " + Name + "\n Contact Number: " + ContactNumber + "\n Location: " + Location;
    }
}
