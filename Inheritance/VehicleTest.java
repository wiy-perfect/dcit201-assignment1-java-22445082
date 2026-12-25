package Inheritance;
import java.util.ArrayList;
import java.util.List;

public class VehicleTest {
    public static void main(String[] args){
        List<Vehicle> vehicles = new ArrayList<>();

        Taxi taxi = new Taxi("A12220", 40, false);
        vehicles.add(taxi);
        IntercityBus intercityBus = new IntercityBus("D2245099", 35, 40, "Avant Inc.");
        vehicles.add(intercityBus);
        VipBus vipBus = new VipBus("D234322", 50, 40,true);
        vehicles.add(vipBus);
        Trotro trotro = new Trotro("A334456", 10, 40, "Dansoman");
        vehicles.add(trotro);

        for(Vehicle vehicle: vehicles){
            System.out.print(vehicle.getDetails());
            System.out.print("Fare for a 20km trip:" + vehicle.calculateFare(20));

        }



        

    }
    
}

