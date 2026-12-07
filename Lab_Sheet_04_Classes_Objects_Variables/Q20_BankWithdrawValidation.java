// Question 20: Create a class BankAccount with fields balance, and a class variable bankCode. Use local variables to ensure withdrawal does not exceed balance.

public class Q20_BankWithdrawValidation {
    double balance;
    static String bankCode = "ICIC0001";

    void withdraw(double amount) {
        double currentBal = balance;
        if (amount <= currentBal && amount > 0) {
            balance = currentBal - amount;
            System.out.println("[" + bankCode + "] Withdrawn: " + amount + " | Remaining: " + balance);
        } else {
            System.out.println("[" + bankCode + "] Insufficient balance or invalid amount.");
        }
    }

    public static void main(String[] args) {
        Q20_BankWithdrawValidation acc = new Q20_BankWithdrawValidation();
        acc.balance = 3000.0;
        acc.withdraw(1200.0);
        acc.withdraw(2500.0);
    }
}
