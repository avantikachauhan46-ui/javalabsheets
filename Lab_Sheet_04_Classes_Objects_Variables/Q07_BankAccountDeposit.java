// Question 7: Create a class BankAccount with fields accountNumber, balance, and a class variable bankName. Use local variables in deposit method.

public class Q07_BankAccountDeposit {
    String accountNumber;
    double balance;
    static String bankName = "State Bank of India";

    void deposit(double amount) {
        double updatedBalance = balance + amount;
        balance = updatedBalance;
        System.out.println(bankName + " | Acc: " + accountNumber + " | Deposited: " + amount + " | New Balance: " + balance);
    }

    public static void main(String[] args) {
        Q07_BankAccountDeposit acc = new Q07_BankAccountDeposit();
        acc.accountNumber = "SBIN001234";
        acc.balance = 5000.0;
        acc.deposit(2500.0);
    }
}
