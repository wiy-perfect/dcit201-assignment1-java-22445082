// Lemuel Nkrumah
// Student ID: 22445082
// Question 4: Abstraction (Student Notification Service)

package Abstraction;

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification n){
        notifications.add(n);
    }

    public double sendAll(){
        double total = 0;
        for (Notification n : notifications){
            System.out.println(n.send());
            System.out.println();
            if (n.isValidRecipient()){
                total += n.getCost();
            }
        }
        return total;
    }

    public void scheduleAll(String dateTime){
        for (Notification n : notifications){
            if (n.isValidRecipient() && n instanceof Schedulable){
                Schedulable s = (Schedulable) n;
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}
