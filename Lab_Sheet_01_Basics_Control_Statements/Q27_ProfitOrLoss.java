// Question 27: Input the cost price and selling price of an item. Determine profit or loss, and by how much, using if-else.

import java.util.Scanner;

public class Q27_ProfitOrLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Cost Price and Selling Price: ");
        double cp = sc.nextDouble();
        double sp = sc.nextDouble();

        if (sp > cp) {
            System.out.println("Profit of Rs. " + (sp - cp));
        } else if (cp > sp) {
            System.out.println("Loss of Rs. " + (cp - sp));
        } else {
            System.out.println("No Profit, No Loss.");
        }
        sc.close();
    }
}
