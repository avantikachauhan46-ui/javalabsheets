// Question 21: Create a class Palindrome with a method using local variables to check if a number is palindrome. Add a class variable countChecks.

public class Q21_PalindromeCounter {
    static int countChecks = 0;

    boolean isPalindrome(int num) {
        countChecks++;
        int temp = num, rev = 0;
        while (temp > 0) {
            rev = rev * 10 + (temp % 10);
            temp /= 10;
        }
        return rev == num;
    }

    public static void main(String[] args) {
        Q21_PalindromeCounter p = new Q21_PalindromeCounter();
        System.out.println("121 is Palindrome: " + p.isPalindrome(121));
        System.out.println("123 is Palindrome: " + p.isPalindrome(123));
        System.out.println("Total Checks: " + countChecks);
    }
}
