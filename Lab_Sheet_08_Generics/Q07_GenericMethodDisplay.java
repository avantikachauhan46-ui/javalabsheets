// Question 7: Create a generic method display() that can display Integer, Double, String and Character values.

public class Q07_GenericMethodDisplay {
    public static <T> void display(T element) {
        System.out.println("Value: " + element + " (" + element.getClass().getSimpleName() + ")");
    }

    public static void main(String[] args) {
        display(42);
        display(3.14);
        display("COER University");
        display('A');
    }
}
