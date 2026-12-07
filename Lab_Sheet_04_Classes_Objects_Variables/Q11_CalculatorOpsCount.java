// Question 11: Create a class Calculator with methods for add, subtract, multiply, divide using local variables. Add a class variable operationsCount to count total operations done.

public class Q11_CalculatorOpsCount {
    static int operationsCount = 0;

    double add(double a, double b) { operationsCount++; double res = a + b; return res; }
    double subtract(double a, double b) { operationsCount++; double res = a - b; return res; }
    double multiply(double a, double b) { operationsCount++; double res = a * b; return res; }
    double divide(double a, double b) { operationsCount++; double res = b != 0 ? a / b : 0; return res; }

    public static void main(String[] args) {
        Q11_CalculatorOpsCount calc = new Q11_CalculatorOpsCount();
        System.out.println("Add: " + calc.add(10, 5));
        System.out.println("Multiply: " + calc.multiply(4, 3));
        System.out.println("Total Operations: " + operationsCount);
    }
}
