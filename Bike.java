
/**
 * Write a description of class Bike here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Bike extends Vehicle
{
    private int engineCapacity;
    
    public Bike(String brandName, int VehicleId, double BasePrice, int engineCapacity){
        super(brandName, VehicleId, BasePrice);
        this.engineCapacity = engineCapacity;
    }
    
    double calculateFinalPrice(){
        return BasePrice + calculateTax();
    }
}