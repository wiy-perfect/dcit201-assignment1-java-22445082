package Inheritance;
public class Vehicle {
    private final String registrationNumber;
    private int capacity;
    protected double baseFare;
    final double RATE_PER_KM = 2.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare){
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber(){
        return registrationNumber;
    }

    public int getCapacity(){
        return capacity;
    }

    public double calculateFare(double km){
        return baseFare + RATE_PER_KM *km;
    }

    public String getDetails(){
        return "Registration number:" +registrationNumber + "\n"+
               "Capacity:" + capacity + "\n";
    }

}
