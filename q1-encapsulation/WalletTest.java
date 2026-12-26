// Name: Nana Kojo Sika Adu | Student ID: 22443617 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("Valid deposit: " + ama.deposit(8000));
        System.out.println("Invalid deposit: " + ama.deposit(-50));
        System.out.println("Wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 10, "1234"));
        System.out.println("More than balance: " + kofi.withdraw(1000, "4321"));
        System.out.println("Over daily limit: " + ama.withdraw(4500, "1234"));
        System.out.println("Bad new PIN: " + ama.changePin("1234", "56"));
        System.out.println("Change PIN: " + ama.changePin("1234", "5678"));

        try {
            new MoMoWallet("Test User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }        System.out.println("Transactions: Ama " + ama.getTransactionCount()
                + ", Kofi " + kofi.getTransactionCount());

        System.out.println(ama);
        System.out.println(kofi);
    }
}