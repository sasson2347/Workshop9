
/**
 * Write a description of class Car here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Car extends Vehicle
{
    private int numberOfDoors;
    private String fuelType;
    
    public Car(String brandName, int VehicleId, double BasePrice, int numberOfDoors, String fuelType){
    
        super(brandName, VehicleId, BasePrice);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
    }
    
    double calculateFinalPrice(){
        double tax = calculateTax();
        double luxuryCharge = 0.05 * BasePrice;
        return BasePrice + tax + luxuryCharge;
    }
}