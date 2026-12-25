# dcit201-assignment1-java-22445082

## Lemuel Nkrumah 
## ID  : 22445082
##Public repo link : https://github.com/wiy-perfect/dcit201-assignment1-java-22445082

### How to run MomoWallet.java and WalletTest.java :


### Output for question 1:

### Q1:
MomoWallet class has no setBalance because set balance would allow users to change how much money they have left in their wallet.
The class also has no getPin(), to prevent unauthorized users from viewing walllet PINS.

if balance were public, it could be modified from anywhere. Attacker would be able to chage their balances as well.



### Q2:
Class Hierarchy

                       Vehicle
                         |
                        /|\
                       / | \
                      /  |  \
                     /   |   \
                Taxi   VipBus IntercityBus




### Q3:
Compile-time polymorphism (method overloading) is in Payroll. There are two calculateBonus methods, calculateBonus(Employee e) and calculateBonus(Employee e, double percent). The compiler looks at how many arguments are passed and picks the right one before the program runs.

Run-time polymorphism (method overriding) is in the subclasses. HourlyEmployee and CommissionEmployee override calculatePay() and getRole(), and Intern overrides only getRole(). Java decides which version to call while the program is running, based on the actual object. This is what happens in totalPayroll() and in the loop in PayrollTest.

Each employee prints the correct role even though the array type is Employee[] because the array only holds references to the objects. Each object is still a HourlyEmployee, CommissionEmployee, Intern or Employee. When toString() calls getRole() and calculatePay(), Java uses dynamic method dispatch and runs the version from the object's real class, not from the Employee type of the array. That is why toString() calls the methods and does not use the fields directly.

### Output for question 3:
```
Staff ID: S001
Name: Ama Mensah
Role: Salaried
Pay: GHS 4500.00

Staff ID: S002
Name: Kofi Boateng
Role: Hourly
Pay: GHS 4750.00

Staff ID: S003
Name: Akosua Owusu
Role: Commission
Pay: GHS 3500.00

Staff ID: S004
Name: Yaw Asante
Role: Intern
Pay: GHS 1200.00

Total payroll: GHS 13950.00
Bonus for Akosua Owusu (10%): GHS 350.00
Bonus for Akosua Owusu (15%): GHS 525.00

Ama Mensah is on a fixed amount
Kofi Boateng worked 180 hours
Akosua Owusu sold GHS 30000.00
Yaw Asante is on a fixed amount
```
