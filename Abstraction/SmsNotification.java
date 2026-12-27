// Lemuel Nkrumah
// Student ID: 22445082
// Question 4: Abstraction (Student Notification Service)

package Abstraction;

public class SmsNotification extends Notification implements Schedulable {
    public static final double COST_PER_PART = 0.05;
    public static final int CHARS_PER_PART = 160;

    public SmsNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "SMS";
    }

    @Override
    public boolean isValidRecipient(){
        String number = getRecipient();
        if (number.length() != 10){
            return false;
        }
        if (number.charAt(0) != '0'){
            return false;
        }
        for (int i = 0; i < number.length(); i++){
            if (!Character.isDigit(number.charAt(i))){
                return false;
            }
        }
        return true;
    }

    @Override
    public double getCost(){
        int length = getMessage().length();
        int parts = length / CHARS_PER_PART;
        if (length % CHARS_PER_PART != 0){
            parts++;
        }
        return parts * COST_PER_PART;
    }

    @Override
    public String schedule(String dateTime){
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
