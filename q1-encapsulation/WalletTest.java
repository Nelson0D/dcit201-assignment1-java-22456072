//name: Nelson Owusu Duodu   Student ID: 22456072   Question 1
public class WalletTest {
    public static void main(String[] args) {
        MomoWallet kofi = new MomoWallet("Kofi Ampadu", "0201234567", "2012");
        MomoWallet kwame = new MomoWallet("Kwame Boateng", "0541234567", "2057");

        System.out.println("Valid deposit: " + kofi.deposit(5000));
        System.out.println("Invalid deposit: " + kofi.deposit(-50));


        System.out.println("Withdrawal with wrong pin: " + kofi.withdraw(100, "2021"));
        System.out.println("Successful withdrawal: " + kofi.withdraw(200, "2012"));


        System.out.println("Transfer: " + kofi.transfer(kwame, 200, "2012"));

        System.out.println("Larger withdrawal: " + kwame.withdraw(200, "2057"));
        System.out.println("Over daily limit: " + kofi.withdraw(2000, "2057"));

        System.out.println("PIN Change: " + kofi.changePin("2012", "5394"));

        try {
            new MomoWallet("John", "020334", "3475");
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println(kofi);
        System.out.println(kwame);

    }
}