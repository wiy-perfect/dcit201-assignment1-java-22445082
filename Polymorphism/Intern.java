// Lemuel Nkrumah
// Student ID: 22445082
// Question 3: Polymorphism

package Polymorphism;

public class Intern extends Employee{
    public static final double STIPEND = 1200.0;

    public Intern(String name, String staffId){
        super(name, staffId, STIPEND);
    }

    @Override
    public String getRole(){
        return "Intern";
    }
}
