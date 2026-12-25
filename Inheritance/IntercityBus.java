package Inheritance;
public class IntercityBus extends Vehicle{
    private String company;

    public IntercityBus(String registrationNumber, int capcaity, double basefare, String company){
        super(registrationNumber, capcaity, basefare);
        this.company = company;
    }

    public String getCompany(){
        return company;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + "\nCompany: " + company;
    }
}