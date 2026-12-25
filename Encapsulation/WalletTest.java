package Encapsulation;
public class WalletTest {
    public static void main(String[] args){
        MomoWallet wallet1 = new MomoWallet("Jeffery Konadu", "0244506898", "0786");
        MomoWallet wallet2 = new MomoWallet("Hillary Barns", "0204566656", "0232");

        wallet1.deposit(500);
        wallet2.deposit(-1233);

        wallet1.withdraw(30, "4444");
        wallet2.withdraw(70, "0232");

        wallet1.deposit(3000000);
        wallet1.transfer(wallet2, 300, "0786");

        wallet1.withdraw(5900, "0786");

        wallet2.changePin("0232", "3023");

        MomoWallet wallet3 = new MomoWallet("James Ashun", "02022998", "0900");

        wallet1.toString();
        wallet2.toString();
    }
}
