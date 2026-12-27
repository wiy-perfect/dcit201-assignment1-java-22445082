// Lemuel Nkrumah
// Student ID: 22445082
// Question 3: Polymorphism

package Polymorphism;

public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private int hoursWorked;
    public static final int NORMAL_HOURS = 160;

    public HourlyEmployee(String name,String staffId,double monthlyPay, double hourlyRate, int hoursWorked){
        super(name, staffId, monthlyPay);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public int getHoursWorked(){
        return hoursWorked;
    }

    @Override
    public double calculatePay(){
        if (hoursWorked <= NORMAL_HOURS){
            return hourlyRate * hoursWorked;
        }
        int extraHours = hoursWorked - NORMAL_HOURS;
        return hourlyRate * NORMAL_HOURS + extraHours * hourlyRate * 1.5;
    }

    @Override
    public String getRole(){
        return "Hourly";
    }
}
