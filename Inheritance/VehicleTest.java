// Lemuel Nkrumah
// Student ID: 22445082
// Question 2: Inheritance (Transport Fares)

package Inheritance;

public class VehicleTest {
    public static void main(String[] args){
        Vehicle[] vehicles = new Vehicle[4];

        vehicles[0] = new Trotro("GR-1234-24", 15, 5, "Madina - Circle");
        vehicles[1] = new Taxi("GT-5678-23", 10, true);
        vehicles[2] = new IntercityBus("GW-2468-22", 50, 40, "VIP Jeoun");
        vehicles[3] = new VipBus("GN-1357-24", 45, 40, "STC", true);

        for (Vehicle v : vehicles){
            System.out.println(v.getDetails());
            System.out.println("Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20)));
            System.out.println();
        }
    }
}
