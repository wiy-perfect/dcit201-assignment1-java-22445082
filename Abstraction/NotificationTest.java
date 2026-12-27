// Lemuel Nkrumah
// Student ID: 22445082
// Question 4: Abstraction (Student Notification Service)

package Abstraction;

public class NotificationTest {
    public static void main(String[] args){
        NotificationService service = new NotificationService();

        String longMessage = "Dear students, the DCIT 201 mid-semester exam has been moved from Monday to Wednesday at 9am in the JQB lecture hall. "
                           + "Please come with your student ID card and a pen. Latecomers will not be allowed in.";

        service.add(new SmsNotification("0241234567", "Lecture moved to 2pm today"));
        service.add(new SmsNotification("0551234567", longMessage));
        service.add(new EmailNotification("kofi.boateng@st.ug.edu.gh", "Your assignment has been graded. Check the portal for your score."));
        service.add(new PushNotification("tok_8f3a9b2c7d", "New announcement from the faculty"));
        service.add(new SmsNotification("24123", "This number is invalid"));
        service.add(new EmailNotification("ama.mensah.com", "This email address is invalid"));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));
        System.out.println();

        service.scheduleAll("2026-01-10 08:00");
    }
}
