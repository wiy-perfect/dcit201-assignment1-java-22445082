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

    



    




}