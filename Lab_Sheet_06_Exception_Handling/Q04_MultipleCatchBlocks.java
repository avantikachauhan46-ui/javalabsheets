// Question 4: Accept two numbers, perform division, access an array element by index, and handle ArithmeticException, ArrayIndexOutOfBoundsException, and NumberFormatException.

import java.util.Scanner;

public class Q04_MultipleCatchBlocks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {5, 10, 15, 20, 25};
        try {
            System.out.print("Enter two numbers: ");
            int a = Integer.parseInt(sc.next());
            int b = Integer.parseInt(sc.next());
            System.out.println("Division: " + (a / b));

            System.out.print("Enter array index: ");
            int idx = Integer.parseInt(sc.next());
            System.out.println("Array value: " + arr[idx]);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: Division by zero.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: Index out of bounds.");
        } catch (NumberFormatException e) {
            System.out.println("Caught NumberFormatException: Please enter valid integers.");
        }
        sc.close();
    }
}
