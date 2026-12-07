// Question 3: Store a number as a String and convert it into an integer using Integer.parseInt(). Handle NumberFormatException.

public class Q03_NumberFormatException {
    public static void main(String[] args) {
        String input = "123abc";
        try {
            int num = Integer.parseInt(input);
            System.out.println("Parsed number: " + num);
        } catch (NumberFormatException e) {
            System.out.println("Error: '" + input + "' is not a valid integer.");
        }
    }
}
