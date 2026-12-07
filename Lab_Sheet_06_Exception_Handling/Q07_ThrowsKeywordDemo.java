// Question 7: Create checkAge(int age) declaring an exception using throws if age < 18, and handle it in main().

public class Q07_ThrowsKeywordDemo {
    static void checkAge(int age) throws Exception {
        if (age < 18) {
            throw new Exception("Age " + age + " is under 18. Not eligible.");
        }
        System.out.println("Age " + age + " is eligible.");
    }

    public static void main(String[] args) {
        try {
            checkAge(16);
        } catch (Exception e) {
            System.out.println("Handled Exception: " + e.getMessage());
        }
    }
}
