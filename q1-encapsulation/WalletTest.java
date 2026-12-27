/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 1
 */

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Konadu Appiah", "0204448672", "2243");
        MoMoWallet wallet2 = new MoMoWallet("Sarfoa Adu", "0503266978", "0921");

        System.out.println("=== 1. Valid and Invalid Deposits ===");
        System.out.println("Make a deposit of GHS 2500 into wallet1: " + wallet1.deposit(2500.0));
        System.out.println("Make a deposit of GHS -60 into wallet1 (invalid): " + wallet1.deposit(-60.0));
        System.out.println("Make a deposit of GHS 0 into wallet1 (invalid): " + wallet1.deposit(0.0));

        System.out.println("\n=== 2. Withdrawal with Wrong PIN ===");
        System.out.println("Withdraw GHS 140 with wrong PIN: " + wallet1.withdraw(140.0, "0997"));

        System.out.println("\n=== 3. Valid Withdrawal ===");
        System.out.println("Withdraw GHS 550 with correct PIN: " + wallet1.withdraw(550.0, "2243"));

        System.out.println("\n=== 4. Transfer Between Wallets ===");
        System.out.println("Transfer GHS 640 from wallet1 to wallet2: " + wallet1.transfer(wallet2, 640.0, "2243"));

        System.out.println("\n=== 5. Withdrawal Exceeding Balance ===");
        // Current balance of wallet1 is 2500 - 550 - 640 = 1310
        System.out.println("Withdraw GHS 3000 (exceeds balance): " + wallet1.withdraw(3000.0, "2243"));

        System.out.println("\n=== 6. Withdrawal Exceeding Daily Limit ===");
        // wallet1 has already withdrawn 1190 today (550 withdraw + 640 transfer). Remaining daily limit is 3810.
        wallet1.deposit(6000.0);
        System.out.println("Withdraw GHS 4500 (exceeds 5000 daily limit): " + wallet1.withdraw(4500.0, "2243"));

        System.out.println("\n=== 7. Changing PIN ===");
        System.out.println("Change PIN with wrong initial PIN: " + wallet1.changePin("0000", "9877"));
        System.out.println("Change PIN with correct initial PIN: " + wallet1.changePin("2243", "4444"));
        System.out.println("Withdraw GHS 100 using updated PIN: " + wallet1.withdraw(100.0, "4444"));

        System.out.println("\n=== 8. Invalid Phone Number Exception ===");
        try {
            MoMoWallet badWallet = new MoMoWallet("Kate Owusu", "09488756", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        System.out.println("\n=== 9. Final Wallet States ===");
        System.out.println("Wallet 1: " + wallet1 + " | Transactions: " + wallet1.getTransactionCount());
        System.out.println("Wallet 2: " + wallet2 + " | Transactions: " + wallet2.getTransactionCount());
    }
}
