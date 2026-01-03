
/**
 * Write a description of class VehicleApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VehicleApp
{
    public static void main(){
        Car c1 = new Car("Ford", 101, 3500000, 4, "Diesel");
        Bike b1 = new Bike("Yamaha", 201, 250000, 200);
        
        c1.displayVehicleInfo();
        System.out.println("Tax: "+c1.calculateTax());
        System.out.println("Final Price: "+c1.calculateFinalPrice());
        
        b1.displayVehicleInfo();
        System.out.println("Tax: "+b1.calculateTax());
        System.out.println("Final Price: "+b1.calculateFinalPrice());
        
    }
}