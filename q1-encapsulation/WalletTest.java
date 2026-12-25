
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(8000));
        System.out.println("Invalid deposit: " + ama.deposit(-50));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(1000, "1234"));
        System.out.println("Transfer: " + ama.transfer(kofi, 500, "1234"));
        System.out.println("More than balance: " + kofi.withdraw(2000, "5678"));
        System.out.println("Over daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("PIN change, wrong old PIN: " + ama.changePin("0000", "4321"));
        System.out.println("PIN change, bad new PIN: " + ama.changePin("1234", "12"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Old PIN after change: " + ama.withdraw(100, "1234"));
        System.out.println("New PIN after change: " + ama.withdraw(100, "4321"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            new MoMoWallet("Bad PIN", "0241112222", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(ama.getOwnerName() + " phone: " + ama.getPhoneNumber());
        System.out.println("Balance: " + ama.getBalance());
        System.out.println("Transactions: " + ama.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}