// Question 2: Create a BankAccount class with private accountNumber, accountHolder, and balance. Add deposit(double) and withdraw(double) with validation.

public class Q02_BankAccountEncapsulation {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public void setAccountNumber(String acc) { this.accountNumber = acc; }
    public void setAccountHolder(String holder) { this.accountHolder = holder; }
    public void setBalance(double bal) { this.balance = bal; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | Remaining Balance: " + balance);
        } else {
            System.out.println("Invalid withdrawal or insufficient funds.");
        }
    }

    public static void main(String[] args) {
        Q02_BankAccountEncapsulation b = new Q02_BankAccountEncapsulation();
        b.setAccountNumber("ACC1001");
        b.setAccountHolder("Avantika");
        b.setBalance(5000);
        b.deposit(1500);
        b.withdraw(8000);
        b.withdraw(2000);
    }
}
