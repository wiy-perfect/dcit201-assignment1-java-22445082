// Lemuel Nkrumah
// Student ID: 22445082
// Question 2: Inheritance (Transport Fares)

package Inheritance;

public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km){
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails(){
        String wifi = "No";
        if (hasWifi){
            wifi = "Yes";
        }
        return super.getDetails() + " | Wi-Fi: " + wifi;
    }
}
