// Lemuel Nkrumah
// Student ID: 22445082
// Question 1: Encapsulation (Mobile Money Wallet)

package Encapsulation;

public class WalletTest {
    public static void main(String[] args){
        MoMoWallet wallet1 = new MoMoWallet("Jeffery Konadu", "0244506898", "0786");
        MoMoWallet wallet2 = new MoMoWallet("Hillary Barns", "0204566656", "0232");

        System.out.println("Deposit GHS 2000 into wallet 1: " + wallet1.deposit(2000));
        System.out.println("Deposit GHS -500 into wallet 2: " + wallet2.deposit(-500));

        System.out.println("Withdraw GHS 100 from wallet 1 with wrong PIN: " + wallet1.withdraw(100, "4444"));
        System.out.println("Withdraw GHS 100 from wallet 1 with correct PIN: " + wallet1.withdraw(100, "0786"));

        System.out.println("Transfer GHS 300 from wallet 1 to wallet 2: " + wallet1.transfer(wallet2, 300, "0786"));

        System.out.println("Withdraw GHS 1000 from wallet 2 (balance is only 300): " + wallet2.withdraw(1000, "0232"));

        wallet1.deposit(10000);
        System.out.println("Withdraw GHS 4800 from wallet 1 (already used 400 today): " + wallet1.withdraw(4800, "0786"));

        System.out.println("Change wallet 2 PIN from 0232 to 3023: " + wallet2.changePin("0232", "3023"));
        System.out.println("Withdraw GHS 50 from wallet 2 with old PIN: " + wallet2.withdraw(50, "0232"));
        System.out.println("Withdraw GHS 50 from wallet 2 with new PIN: " + wallet2.withdraw(50, "3023"));

        try {
            MoMoWallet wallet3 = new MoMoWallet("James Ashun", "02022998", "0900");
            System.out.println(wallet3);
        } catch (IllegalArgumentException e){
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }

        System.out.println();
        System.out.println(wallet1 + " | Transactions: " + wallet1.getTransactionCount());
        System.out.println(wallet2 + " | Transactions: " + wallet2.getTransactionCount());
    }
}
