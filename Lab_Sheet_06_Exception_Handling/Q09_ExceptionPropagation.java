// Question 9: Create method1(), method2(), method3() where method3() generates ArithmeticException and propagates to main().

public class Q09_ExceptionPropagation {
    static void method3() {
        int res = 10 / 0; // Generates ArithmeticException
    }
    static void method2() {
        method3();
    }
    static void method1() {
        method2();
    }

    public static void main(String[] args) {
        try {
            method1();
        } catch (ArithmeticException e) {
            System.out.println("Caught propagated exception in main(): " + e);
        }
    }
}
