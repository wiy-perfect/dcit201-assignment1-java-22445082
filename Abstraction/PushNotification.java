// Lemuel Nkrumah
// Student ID: 22445082
// Question 4: Abstraction (Student Notification Service)

package Abstraction;

public class PushNotification extends Notification {

    public PushNotification(String deviceToken, String message){
        super(deviceToken, message);
    }

    @Override
    public String getChannel(){
        return "Push";
    }

    @Override
    public boolean isValidRecipient(){
        String token = getRecipient();
        return token.startsWith("tok_") && token.length() >= 12;
    }

    @Override
    public double getCost(){
        return 0;
    }
}
