// Question 9: Create an ArrayList<Integer>. Add 10 numbers and display them using a loop.

import java.util.ArrayList;

public class Q09_GenericArrayListTenNumbers {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 10; i++) list.add(i * 10);

        System.out.print("ArrayList elements: ");
        for (int num : list) System.out.print(num + " ");
        System.out.println();
    }
}
