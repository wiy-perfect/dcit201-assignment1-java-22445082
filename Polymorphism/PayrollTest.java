// Lemuel Nkrumah
// Student ID: 22445082
// Question 3: Polymorphism

package Polymorphism;

public class PayrollTest {
    public static void main(String[] args){
        Employee[] staff = new Employee[4];

        staff[0] = new Employee("Ama Mensah", "S001", 4500);
        staff[1] = new HourlyEmployee("Kofi Boateng", "S002", 0, 25, 180);
        staff[2] = new CommissionEmployee("Akosua Owusu", "S003", 2000, 30000, 0.05);
        staff[3] = new Intern("Yaw Asante", "S004");

        for(Employee e : staff){
            System.out.println(e);
            System.out.println();
        }

        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));

        System.out.println("Bonus for " + staff[2].getName() + " (10%): GHS " + String.format("%.2f", Payroll.calculateBonus(staff[2])));
        System.out.println("Bonus for " + staff[2].getName() + " (15%): GHS " + String.format("%.2f", Payroll.calculateBonus(staff[2], 15)));
        System.out.println();

        for(Employee e : staff){
            System.out.println(Payroll.describe(e));
        }
    }
}
