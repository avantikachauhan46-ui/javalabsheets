// Question 9: Create a Java program to compare two strings for lexicographic order without using built-in compare functions (use relational operators on characters).

import java.util.Scanner;

public class Q09_LexicographicStringCompare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String s1 = sc.next();
        System.out.print("Enter second string: ");
        String s2 = sc.next();

        int len = Math.min(s1.length(), s2.length());
        int diff = 0;
        for (int i = 0; i < len; i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                diff = s1.charAt(i) - s2.charAt(i);
                break;
            }
        }
        if (diff == 0) diff = s1.length() - s2.length();

        if (diff < 0) System.out.println(s1 + " comes before " + s2);
        else if (diff > 0) System.out.println(s2 + " comes before " + s1);
        else System.out.println("Both strings are equal.");
        sc.close();
    }
}
