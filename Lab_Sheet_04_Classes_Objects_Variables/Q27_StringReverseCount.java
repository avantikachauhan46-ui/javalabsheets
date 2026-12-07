// Question 27: Create a class StringReverse with a method using local variables to reverse a string. Add a class variable totalReversals.

public class Q27_StringReverseCount {
    static int totalReversals = 0;

    String reverse(String str) {
        totalReversals++;
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }
        return rev;
    }

    public static void main(String[] args) {
        Q27_StringReverseCount sr = new Q27_StringReverseCount();
        System.out.println("Reversed: " + sr.reverse("JavaLab"));
        System.out.println("Total Reversals: " + totalReversals);
    }
}
