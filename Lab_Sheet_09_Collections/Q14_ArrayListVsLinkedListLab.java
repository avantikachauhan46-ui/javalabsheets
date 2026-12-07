// Question 14: Create equivalent ArrayList and LinkedList programs. Perform insertion, deletion, get(), size() and iteration operations.

import java.util.ArrayList;
import java.util.LinkedList;

public class Q14_ArrayListVsLinkedListLab {
    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<>();
        LinkedList<String> linkedList = new LinkedList<>();

        arrayList.add("A"); arrayList.add("B"); arrayList.add(1, "X");
        linkedList.add("A"); linkedList.add("B"); linkedList.add(1, "X");

        System.out.println("ArrayList get(1): " + arrayList.get(1) + " | Size: " + arrayList.size());
        System.out.println("LinkedList get(1): " + linkedList.get(1) + " | Size: " + linkedList.size());

        arrayList.remove(0);
        linkedList.remove(0);

        System.out.print("ArrayList elements: ");
        for (String s : arrayList) System.out.print(s + " ");
        System.out.print("
LinkedList elements: ");
        for (String s : linkedList) System.out.print(s + " ");
        System.out.println();
    }
}
