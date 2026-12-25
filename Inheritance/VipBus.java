package Inheritance;
public class VipBus extends Vehicle{
    private boolean hasWifi;

    public VipBus(String registrationNumbeer, int capacity, double baseFare, boolean hasWifi){
        super(registrationNumbeer, capacity, baseFare);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km){
        double fare = super.calculateFare(km);
        return hasWifi ? fare * 1.5 : fare;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + "Has WiFi: " + hasWifi;
    }
    
}
