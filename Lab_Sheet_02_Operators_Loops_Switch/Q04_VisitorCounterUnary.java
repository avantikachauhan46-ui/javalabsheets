// Question 4: Write a Java program to demonstrate prefix and postfix increment by simulating a counter for visitors entering and leaving a store.

public class Q04_VisitorCounterUnary {
    public static void main(String[] args) {
        int visitors = 10;
        System.out.println("Initial visitors: " + visitors);
        System.out.println("Visitor enters (postfix visitors++): " + (visitors++));
        System.out.println("After postfix: " + visitors);
        System.out.println("Visitor enters (prefix ++visitors): " + (++visitors));
        System.out.println("Visitor leaves (postfix visitors--): " + (visitors--));
        System.out.println("Current visitors: " + visitors);
    }
}
