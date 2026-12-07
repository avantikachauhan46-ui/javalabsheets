// Question 6: Write a program to accept a character and print its ASCII value.

import java.util.Scanner;

public class Q06_AsciiValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        int ascii = (int) ch;

        System.out.println("ASCII value of '" + ch + "' is: " + ascii);
        sc.close();
    }
}
