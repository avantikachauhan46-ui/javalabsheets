// Question 8: Create a generic method that accepts three values of the same type and displays them. Test using Integers, Strings and Doubles.

public class Q08_GenericMethodThreeValues {
    public static <T> void printThree(T a, T b, T c) {
        System.out.println(a + ", " + b + ", " + c);
    }

    public static void main(String[] args) {
        printThree(10, 20, 30);
        printThree("Java", "Python", "C++");
        printThree(1.5, 2.5, 3.5);
    }
}
