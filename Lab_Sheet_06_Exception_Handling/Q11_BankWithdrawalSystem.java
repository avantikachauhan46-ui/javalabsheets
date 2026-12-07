// Question 11: Simple bank withdrawal system with InsufficientBalanceException, negative check, NumberFormatException, and finally block.

import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) { super(msg); }
}

public class Q11_BankWithdrawalSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter account balance: ");
            double balance = Double.parseDouble(sc.next());
            System.out.print("Enter withdrawal amount: ");
            double amount = Double.parseDouble(sc.next());

            if (amount < 0) {
                throw new IllegalArgumentException("Withdrawal amount cannot be negative.");
            }
            if (amount > balance) {
                throw new InsufficientBalanceException("Insufficient balance! Available: " + balance);
            }
            balance -= amount;
            System.out.println("Withdrawal successful. Remaining balance: " + balance);
        } catch (InsufficientBalanceException | IllegalArgumentException e) {
            System.out.println("Transaction Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Please enter numeric values.");
        } finally {
            System.out.println("Bank transaction completed.");
        }
        sc.close();
    }
}
