// Question 8: Write a Java program containing a try-catch block inside another try block (inner: array access, outer: division).

public class Q08_NestedTryCatch {
    public static void main(String[] args) {
        try {
            int a = 50, b = 5;
            System.out.println("Division result: " + (a / b));
            try {
                int[] arr = {1, 2, 3};
                System.out.println(arr[5]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Inner catch: Array index out of range.");
            }
        } catch (ArithmeticException e) {
            System.out.println("Outer catch: Cannot divide by zero.");
        }
    }
}
