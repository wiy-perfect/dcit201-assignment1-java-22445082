// Lemuel Nkrumah
// Student ID: 22445082
// Question 1: Encapsulation (Mobile Money Wallet)

package Encapsulation;

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin){
        if (!isValidPhone(phoneNumber)){
            throw new IllegalArgumentException("Phone number must be 10 digits and start with 0");
        }
        if (!isValidPin(pin)){
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    // checks that every character in the text is a digit
    private boolean isAllDigits(String text){
        for (int i = 0; i < text.length(); i++){
            if (!Character.isDigit(text.charAt(i))){
                return false;
            }
        }
        return true;
    }

    private boolean isValidPhone(String phone){
        return phone != null && phone.length() == 10 && phone.startsWith("0") && isAllDigits(phone);
    }

    private boolean isValidPin(String pin){
        return pin != null && pin.length() == 4 && isAllDigits(pin);
    }

    public boolean deposit(double amount){
        if (amount <= 0){
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin){
        if (!this.pin.equals(pin)){
            return false;
        }
        if (amount <= 0){
            return false;
        }
        if (amount > balance){
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT){
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin){
        if (to == null || to == this){
            return false;
        }
        if (!withdraw(amount, pin)){
            return false;
        }
        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin){
        if (!this.pin.equals(oldPin)){
            return false;
        }
        if (!isValidPin(newPin)){
            return false;
        }
        this.pin = newPin;
        return true;
    }

    public String getOwnerName(){
        return ownerName;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public double getBalance(){
        return balance;
    }

    public int getTransactionCount(){
        return transactionCount;
    }

    public String getMaskedPhone(){
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString(){
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }
}
