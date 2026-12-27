// Lemuel Nkrumah
// Student ID: 22445082
// Question 4: Abstraction (Student Notification Service)

package Abstraction;

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "Email";
    }

    @Override
    public boolean isValidRecipient(){
        String address = getRecipient();
        int atPosition = address.indexOf('@');
        if (atPosition == -1){
            return false;
        }
        int dotPosition = address.indexOf('.', atPosition);
        return dotPosition != -1;
    }

    @Override
    public double getCost(){
        return 0;
    }

    @Override
    public String schedule(String dateTime){
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
