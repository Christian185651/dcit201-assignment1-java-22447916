//wallet test GBLI CHRISTIAN TETTEH 22447916
public class WalletTest {
    public static void main(String[] args) {
        // Create two valid wallets
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        System.out.println("=== 1. Deposits ===");
        System.out.println("Valid deposit (GHS 6000): " + ama.deposit(6000.00));   // true
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.00));       // false

        System.out.println("\n=== 2. Withdrawals (PIN & Balance Checks) ===");
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(500.00, "0000")); // false
        System.out.println("Successful withdrawal (GHS 1200): " + ama.withdraw(1200.00, "1234")); // true

        System.out.println("\n=== 3. Transfers ===");
        System.out.println("Transfer GHS 800 from Ama to Kwame: " + ama.transfer(kwame, 800.00, "1234")); // true
        // Ama's withdrawnToday is now 1200 + 800 = 2000.00

        System.out.println("\n=== 4. Limit & Overdraft Checks ===");
        System.out.println("Withdraw larger than balance (GHS 5000): " + ama.withdraw(5000.00, "1234")); // false (balance is 4000)
        System.out.println("Withdraw breaking daily limit (GHS 3500): " + ama.withdraw(3500.00, "1234")); // false (2000 + 3500 > 5000)

        System.out.println("\n=== 5. PIN Change ===");
        System.out.println("Change PIN (1234 -> 9999): " + ama.changePin("1234", "9999")); // true
        System.out.println("Test old PIN after change: " + ama.withdraw(100.00, "1234")); // false
        System.out.println("Test new PIN after change: " + ama.withdraw(100.00, "9999")); // true

        System.out.println("\n=== 6. Invalid Phone Number Exception ===");
        try {
            MoMoWallet invalidWallet = new MoMoWallet("Kofi Owusu", "2332412345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        System.out.println("\n=== Final Wallet Summaries ===");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kwame + " | Transactions: " + kwame.getTransactionCount());
    }
}
