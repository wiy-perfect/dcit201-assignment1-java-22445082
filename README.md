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



### Q4:
When I tried `new Notification(...)` in main:
```java
Notification n = new Notification("0241234567", "Hello");
```
the compiler gave this error:
```
Abstraction\NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```
Notification is declared abstract, so Java does not allow objects of it to be created. It has abstract methods getChannel(), isValidRecipient() and getCost() that have no body. If we could create a plain Notification, calling send() would call these methods and there would be no code to run. Only a subclass that gives a body to all the abstract methods, like SmsNotification, EmailNotification or PushNotification, can be created. A Notification variable can still hold one of those objects, which is how NotificationService keeps them all in one List<Notification>.

Notification is an abstract class because all notifications share real data and code. Every one has a recipient and a message, the same getters, and the same send() method. An abstract class can hold fields, a constructor and finished methods, and the subclasses inherit them. send() is also final so no subclass can change how a notification is sent, only the parts it depends on.

Schedulable is an interface because scheduling is just an extra ability that some notifications have and others do not. SMS and Email can be scheduled but Push cannot. It has no data, only the schedule() method each class must write. A class can extend only one class, but it can implement many interfaces, so SmsNotification can be a Notification and also be Schedulable. If scheduling was put in Notification, PushNotification would be forced to have a schedule() method it does not support.

### Output for question 4:
```
[SMS] To: 0241234567
Message: Lecture moved to 2pm today
Cost: GHS 0.05

[SMS] To: 0551234567
Message: Dear students, the DCIT 201 mi...
Cost: GHS 0.10

[Email] To: kofi.boateng@st.ug.edu.gh
Message: Your assignment has been grade...
Cost: GHS 0.00

[Push] To: tok_8f3a9b2c7d
Message: New announcement from the facu...
Cost: GHS 0.00

[SMS] Failed: invalid recipient 24123

[Email] Failed: invalid recipient ama.mensah.com

Total cost: GHS 0.15

SMS to 0241234567 scheduled for 2026-01-10 08:00
SMS to 0551234567 scheduled for 2026-01-10 08:00
Email to kofi.boateng@st.ug.edu.gh scheduled for 2026-01-10 08:00
```
