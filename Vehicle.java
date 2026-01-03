
/**
 * Write a description of class Vehicle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Vehicle
{
    protected String brandName; 
    protected int vehicleId;
    protected double BasePrice;
    
    public Vehicle (String brandName, int vehicleId, double BasePrice){
        this.brandName = brandName;
        this.vehicleId = vehicleId;
        this.BasePrice = BasePrice;
    }
    void displayVehicleInfo(){
        System.out.println("Vehicle ID: "+vehicleId);
        System.out.println("Brand Name: "+brandName);
        System.out.println("Base Price: "+BasePrice);
    }
    
    double calculateTax(){
        double tax = 0.1 * BasePrice;
        return tax;
    }
}
