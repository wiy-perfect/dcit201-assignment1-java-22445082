// Lemuel Nkrumah
// Student ID: 22445082
// Question 4: Abstraction (Student Notification Service)

package Abstraction;

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message){
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient(){
        return recipient;
    }

    public String getMessage(){
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send(){
        if (!isValidRecipient()){
            return "[" + getChannel() + "] Failed: invalid recipient " + getRecipient();
        }

        String preview = message;
        if (message.length() > 30){
            preview = message.substring(0, 30) + "...";
        }

        return "[" + getChannel() + "] To: " + getRecipient() + "\n" +
               "Message: " + preview + "\n" +
               "Cost: GHS " + String.format("%.2f", getCost());
    }
}
