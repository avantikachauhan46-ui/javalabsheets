// Question 11: Create ArrayList<Integer> containing ten numbers. Ask the user for a number and use contains() to check existence.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Q11_SearchGenericList {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(5, 12, 19, 24, 33, 41, 56, 68, 72, 90));
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number to search: ");
        int target = sc.nextInt();

        if (numbers.contains(target)) {
            System.out.println(target + " exists in the list.");
        } else {
            System.out.println(target + " does NOT exist in the list.");
        }
        sc.close();
    }
}
