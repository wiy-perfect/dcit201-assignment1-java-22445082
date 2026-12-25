package Inheritance;
public class Taxi extends Vehicle {
    private boolean airconditioned;

    public Taxi(String reg, double baseFare, boolean airconditioned){
        super(reg,4, baseFare);
        this.airconditioned = airconditioned;
    }

    @Override
    public double calculateFare(double km){
        double fare = super.calculateFare(km);
        return airconditioned ? fare * 1.20 : fare ;
    }

    @Override 
    public String getRegistrationNumber(){
        return super.getRegistrationNumber();
    }
    
}
