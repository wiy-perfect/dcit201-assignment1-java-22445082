package Encapsulation;
public class MomoWallet{
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount = 0;
    public static final double DAILY_LIMIT = 5000.0;
    
    public MomoWallet(String ownerName, String phoneNumber, String pin){
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        balance = 0;
        if(phoneNumber.length() == 10 && !phoneNumber.startsWith("0")){ //phone number must start with 0
            throw new IllegalArgumentException("Phone number must be 10 digits and start with a zero ");
        }
        if (pin.length() != 4){
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
    }

    public boolean deposit(double amount){
        if (amount <= 0){
            System.out.print("Deposit amount must be greater than zero");
            return false;
        }
        this.balance += amount;
        transactionCount +=1;
        return true;
    }

    public boolean withdraw(double amount, String pin){
        if (this.pin != pin || balance > amount || amount <= 0  || withdrawnToday +amount > DAILY_LIMIT){
            System.out.println("Error! CHeck the amount or your PIN");
            return false;
        }
        this.balance -= amount;
        System.out.println("Amount successfully withrawn");
        transactionCount += 1;
        return true;
    }

    public boolean transfer(MomoWallet to, double amount, String pin){
        if (to == null || to.ownerName == this.ownerName){
            System.out.print("Error! Retry transaction with correct details");
            return false;
        }
        this.withdraw(amount, pin);
        return true;
    }

    public boolean changePin(String oldPin, String newPin){
        if(this.pin == oldPin && newPin.length()==4){
            this.pin = newPin;
            transactionCount += 1;
            System.out.println("New pin set successfully");
            return true;
        }
        System.out.println("Cannot set new pin.");
        return false;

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
        return phoneNumber.substring(0,3)+ "****" + phoneNumber.substring(7);
    }

    public String toString(){
        return ownerName + (getMaskedPhone()) +":" + String.format("%.2f", getBalance());
    }



    




}