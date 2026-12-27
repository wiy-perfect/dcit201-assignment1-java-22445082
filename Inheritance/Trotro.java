// Lemuel Nkrumah
// Student ID: 22445082
// Question 2: Inheritance (Transport Fares)

package Inheritance;

public class Trotro extends Vehicle {
    private String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route){
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km){
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + " | Route: " + route;
    }
}
