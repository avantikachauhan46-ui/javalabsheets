// Question 15: Pharmacy inventory system with InvalidQuantityException and InsufficientMedicineStockException, multiple catch blocks, and finally.

import java.util.Scanner;

class InvalidQuantityException extends Exception {
    public InvalidQuantityException(String msg) { super(msg); }
}

class InsufficientMedicineStockException extends Exception {
    public InsufficientMedicineStockException(String msg) { super(msg); }
}

public class Q15_PharmacyInventorySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Medicine Name: ");
            String med = sc.nextLine();
            System.out.print("Enter Available Quantity: ");
            int avail = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Required Quantity: ");
            int req = Integer.parseInt(sc.nextLine());

            if (avail < 0 || req < 0) {
                throw new InvalidQuantityException("Quantities cannot be negative.");
            }
            if (req > avail) {
                throw new InsufficientMedicineStockException("Insufficient stock for " + med + ". Available: " + avail);
            }
            System.out.println("Dispensed " + req + " units of " + med + ". Remaining stock: " + (avail - req));
        } catch (InvalidQuantityException | InsufficientMedicineStockException e) {
            System.out.println("Inventory Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Quantities must be whole numbers.");
        } finally {
            System.out.println("Inventory transaction is completed.");
        }
        sc.close();
    }
}
