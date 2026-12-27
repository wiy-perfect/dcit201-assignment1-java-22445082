# dcit201-assignment1-java-22445082

## Lemuel Nkrumah
## ID : 22445082
## Public repo link : https://github.com/wiy-perfect/dcit201-assignment1-java-22445082

### Use of AI
I used AI to refine the wording of my answers in this README. I also used it to find boilerplate code for some methods I was not clear on. The design of the classes and the testing are my own, and I went through all the code to make sure I understand it.

### How to run
Each question is in its own folder, and each folder is a Java package. Run these commands from the main folder of the repository (the folder this README is in).

Question 1:
```
javac Encapsulation/*.java
java Encapsulation.WalletTest
```

Question 2:
```
javac Inheritance/*.java
java Inheritance.VehicleTest
```

Question 3:
```
javac Polymorphism/*.java
java Polymorphism.PayrollTest
```

Question 4:
```
javac Abstraction/*.java
java Abstraction.NotificationTest
```



### Q1:
The MoMoWallet class has no setBalance() because it would let anyone change how much money is in the wallet without making a deposit or withdrawal. The balance should only change through deposit(), withdraw() and transfer(), because those methods check the amount, the PIN and the daily limit before anything happens.

The class also has no getPin(), so no other class can read a user's PIN. The PIN is only used inside the class to compare with what the user enters. If there was a getPin(), any part of the program could see it and use it to withdraw from someone else's wallet.

If balance were public, it could be modified from anywhere in the program. Someone could write wallet.balance = 1000000 and give themselves money without depositing anything. They could also set a negative balance or take money out without the PIN, and none of the rules in withdraw() would run. The transaction count and the daily limit would also be wrong, because those are only updated inside the methods.

### Output for question 1:
```
Deposit GHS 2000 into wallet 1: true
Deposit GHS -500 into wallet 2: false
Withdraw GHS 100 from wallet 1 with wrong PIN: false
Withdraw GHS 100 from wallet 1 with correct PIN: true
Transfer GHS 300 from wallet 1 to wallet 2: true
Withdraw GHS 1000 from wallet 2 (balance is only 300): false
Withdraw GHS 4800 from wallet 1 (already used 400 today): false
Change wallet 2 PIN from 0232 to 3023: true
Withdraw GHS 50 from wallet 2 with old PIN: false
Withdraw GHS 50 from wallet 2 with new PIN: true
Invalid phone number caught: Phone number must be 10 digits and start with 0

Jeffery Konadu (024****898): GHS 11600.00 | Transactions: 4
Hillary Barns (020****656): GHS 250.00 | Transactions: 2
```



### Q2:
Class Hierarchy

                     Vehicle
                        |
               -------------------
              |         |         |
            Trotro     Taxi   IntercityBus
                                  |
                                VipBus

### Output for question 2:
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00

Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: GW-2468-22 | Capacity: 50 | Company: VIP Jeoun
Fare for 20 km: GHS 70.00

Reg: GN-1357-24 | Capacity: 45 | Company: STC | Wi-Fi: Yes
Fare for 20 km: GHS 105.00
```



### Q3:
Compile time polymorphism (method overloading) is in the Payroll class. There are two calculateBonus methods, calculateBonus(Employee e) and calculateBonus(Employee e, double percent). The compiler checks how many arguments are passed and picks the correct one before the program runs.

Run time polymorphism (method overriding) is in the subclasses. HourlyEmployee and CommissionEmployee override calculatePay() and getRole(), and Intern overrides only getRole(). Java decides which version to call while the program is running, based on the actual object. This happens in totalPayroll() and in the loop in PayrollTest.

Each employee prints the correct role even though the array type is Employee[]. The array only holds references, and each object is still an HourlyEmployee, CommissionEmployee, Intern or Employee. When toString() calls getRole() and calculatePay(), Java runs the version from the real class of the object and not from Employee. This is called dynamic method dispatch, and it is the reason toString() calls the methods instead of using the fields directly.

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
When I tried new Notification(...) in main:
```java
Notification n = new Notification("0241234567", "Hello");
```
the compiler gave this error:
```
Abstraction\NotificationTest.java:10: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```
Notification is an abstract class, so Java does not allow us to create an object from it directly. It has three abstract methods, getChannel(), isValidRecipient() and getCost(), which have no body. If we could create a plain Notification, send() would call these methods and there would be no code for them to run. We can only create objects of the subclasses (SmsNotification, EmailNotification and PushNotification), because they give a body to all the abstract methods. A Notification variable can still hold any of these objects, and that is how NotificationService keeps all of them in one List<Notification>.

Notification is an abstract class because all the notifications share the same data and some of the same code. Every notification has a recipient and a message, the same getters and the same send() method. An abstract class can have fields, a constructor and complete methods, and the subclasses inherit all of them. I made send() final so that no subclass can change how a notification is sent.

Schedulable is an interface because scheduling is an extra ability that only some notifications have. SMS and email can be scheduled, but push notifications cannot. Schedulable has no data, only the schedule() method that each class has to write for itself. A class can extend only one class but it can implement many interfaces, so SmsNotification can be a Notification and also be Schedulable. If schedule() was put inside Notification, PushNotification would be forced to have a method it does not support.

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
