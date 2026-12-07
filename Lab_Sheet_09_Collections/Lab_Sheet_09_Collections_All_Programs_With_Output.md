# Lab Sheet 09 Collections — Source Code & Output

## Q1. Create an ArrayList<String> containing ten student names. Display all names and the total size.

**Source Code (`Q01_StudentListArrayList.java`):**
```java
import java.util.ArrayList;

public class Q01_StudentListArrayList {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Avantika");
        students.add("Saanvi");
        students.add("Tanisha");
        students.add("Riya");
        students.add("Vanshika");
        students.add("Aniket");
        students.add("Aarav");
        students.add("Priya");
        students.add("Neha");
        students.add("Rohan");

        System.out.println("Student Names: " + students);
        System.out.println("Total Size: " + students.size());
    }
}
```

**Output:**
```text
Student Names: [Avantika, Saanvi, Tanisha, Riya, Vanshika, Aniket, Aarav, Priya, Neha, Rohan]
Total Size: 10
```

---

## Q2. Create an ArrayList<Integer> containing five marks. Display the first, last and middle elements using get().

**Source Code (`Q02_MarksListGet.java`):**
```java
import java.util.ArrayList;
import java.util.Arrays;

public class Q02_MarksListGet {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>(Arrays.asList(78, 85, 92, 88, 95));
        System.out.println("Marks List: " + marks);
        System.out.println("First Element: " + marks.get(0));
        System.out.println("Middle Element: " + marks.get(marks.size() / 2));
        System.out.println("Last Element: " + marks.get(marks.size() - 1));
    }
}
```

**Output:**
```text
Marks List: [78, 85, 92, 88, 95]
First Element: 78
Middle Element: 92
Last Element: 95
```

---

## Q3. Create an ArrayList<String>. Replace the second student name using set() and remove the fourth student.

**Source Code (`Q03_UpdateStudentName.java`):**
```java
import java.util.ArrayList;
import java.util.Arrays;

public class Q03_UpdateStudentName {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Avantika", "Saanvi", "Tanisha", "Riya", "Vanshika"));
        System.out.println("Original List: " + list);
        list.set(1, "Aayushi"); // Replace 2nd student (index 1)
        list.remove(3);         // Remove 4th student (index 3)
        System.out.println("Updated List: " + list);
    }
}
```

**Output:**
```text
Original List: [Avantika, Saanvi, Tanisha, Riya, Vanshika]
Updated List: [Avantika, Aayushi, Tanisha, Vanshika]
```

---

## Q4. Create a HashSet<String> containing department names with duplicates. Display the resulting unique departments.

**Source Code (`Q04_UniqueDepartmentsHashSet.java`):**
```java
import java.util.HashSet;

public class Q04_UniqueDepartmentsHashSet {
    public static void main(String[] args) {
        HashSet<String> depts = new HashSet<>();
        depts.add("Computer Applications");
        depts.add("Engineering");
        depts.add("Management");
        depts.add("Computer Applications");
        depts.add("Engineering");

        System.out.println("Unique Departments: " + depts);
    }
}
```

**Output:**
```text
Unique Departments: [Engineering, Computer Applications, Management]
```

---

## Q5. Create a TreeSet<Integer> containing ten roll numbers in random order. Display them in sorted order.

**Source Code (`Q05_SortedRollNumbersTreeSet.java`):**
```java
import java.util.Arrays;
import java.util.TreeSet;

public class Q05_SortedRollNumbersTreeSet {
    public static void main(String[] args) {
        TreeSet<Integer> rollNos = new TreeSet<>(Arrays.asList(45, 11, 89, 22, 5, 76, 33, 12, 64, 26));
        System.out.println("Sorted Roll Numbers: " + rollNos);
    }
}
```

**Output:**
```text
Sorted Roll Numbers: [5, 11, 12, 22, 26, 33, 45, 64, 76, 89]
```

---

## Q6. Create an ArrayList<String> of course names. Ask the user for a course and use contains() to check whether it exists.

**Source Code (`Q06_ArrayListCourseSearch.java`):**
```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Q06_ArrayListCourseSearch {
    public static void main(String[] args) {
        ArrayList<String> courses = new ArrayList<>(Arrays.asList("BCA", "MCA", "B.Tech", "BBA", "MBA"));
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter course name to search: ");
        String target = sc.nextLine();

        if (courses.contains(target)) {
            System.out.println(target + " is available.");
        } else {
            System.out.println(target + " is NOT available.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter course name to search: BCA
BCA is available.
```

---

## Q7. Create an ArrayList<Integer> and demonstrate Collections.sort(), reverse(), max(), min() and frequency().

**Source Code (`Q07_CollectionsUtilityMethods.java`):**
```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Q07_CollectionsUtilityMethods {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(20, 10, 40, 20, 30, 20));
        System.out.println("Original: " + nums);
        Collections.sort(nums);
        System.out.println("Sorted: " + nums);
        Collections.reverse(nums);
        System.out.println("Reversed: " + nums);
        System.out.println("Max: " + Collections.max(nums));
        System.out.println("Min: " + Collections.min(nums));
        System.out.println("Frequency of 20: " + Collections.frequency(nums, 20));
    }
}
```

**Output:**
```text
Original: [20, 10, 40, 20, 30, 20]
Sorted: [10, 20, 20, 20, 30, 40]
Reversed: [40, 30, 20, 20, 20, 10]
Max: 40
Min: 10
Frequency of 20: 3
```

---

## Q8. Create a LinkedList<String> representing students waiting for a lab. Use addFirst(), addLast(), removeFirst() and removeLast().

**Source Code (`Q08_LinkedListStudentQueue.java`):**
```java
import java.util.LinkedList;

public class Q08_LinkedListStudentQueue {
    public static void main(String[] args) {
        LinkedList<String> queue = new LinkedList<>();
        queue.add("Riya");
        queue.addFirst("Avantika");
        queue.addLast("Saanvi");
        queue.addLast("Tanisha");
        System.out.println("Lab Queue: " + queue);

        queue.removeFirst();
        queue.removeLast();
        System.out.println("After removeFirst & removeLast: " + queue);
    }
}
```

**Output:**
```text
Lab Queue: [Avantika, Riya, Saanvi, Tanisha]
After removeFirst & removeLast: [Riya, Saanvi]
```

---

## Q9. Create a List<String> and use ListIterator to traverse it. Use set() to replace one element and add() to insert an element during iteration.

**Source Code (`Q09_ListIteratorModification.java`):**
```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class Q09_ListIteratorModification {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>(Arrays.asList("Java", "C", "Python"));
        ListIterator<String> it = items.listIterator();

        while (it.hasNext()) {
            String val = it.next();
            if (val.equals("C")) {
                it.set("C++");
                it.add("JavaScript");
            }
        }
        System.out.println("Modified List: " + items);
    }
}
```

**Output:**
```text
Modified List: [Java, C++, JavaScript, Python]
```

---

## Q10. Create an ArrayList<Integer> and HashSet<Integer> using the same input values. Display both and explain the difference in duplicates and ordering.

**Source Code (`Q10_ListVsSetExperiment.java`):**
```java
import java.util.ArrayList;
import java.util.HashSet;

public class Q10_ListVsSetExperiment {
    public static void main(String[] args) {
        int[] inputs = {50, 10, 30, 10, 50, 20};
        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        for (int n : inputs) {
            list.add(n);
            set.add(n);
        }

        System.out.println("ArrayList (preserves insertion order & duplicates): " + list);
        System.out.println("HashSet (removes duplicates, unordered/hash-based): " + set);
    }
}
```

**Output:**
```text
ArrayList (preserves insertion order & duplicates): [50, 10, 30, 10, 50, 20]
HashSet (removes duplicates, unordered/hash-based): [50, 20, 10, 30]
```

---

## Q11. Create a TreeSet<Integer> for student IDs. Add duplicate IDs and display the unique sorted IDs. Also demonstrate first(), last(), higher() and lower().

**Source Code (`Q11_SortedStudentIdsTreeSet.java`):**
```java
import java.util.TreeSet;

public class Q11_SortedStudentIdsTreeSet {
    public static void main(String[] args) {
        TreeSet<Integer> ids = new TreeSet<>();
        ids.add(105);
        ids.add(101);
        ids.add(110);
        ids.add(105);
        ids.add(103);

        System.out.println("Unique Sorted IDs: " + ids);
        System.out.println("First ID: " + ids.first());
        System.out.println("Last ID: " + ids.last());
        System.out.println("Higher than 103: " + ids.higher(103));
        System.out.println("Lower than 105: " + ids.lower(105));
    }
}
```

**Output:**
```text
Unique Sorted IDs: [101, 103, 105, 110]
First ID: 101
Last ID: 110
Higher than 103: 105
Lower than 105: 103
```

---

## Q12. Create an ArrayList<String> of patient names and a HashSet<String> of unique patient IDs. Add, remove, search and display the records.

**Source Code (`Q12_HospitalPatientList.java`):**
```java
import java.util.ArrayList;
import java.util.HashSet;

public class Q12_HospitalPatientList {
    public static void main(String[] args) {
        ArrayList<String> patientNames = new ArrayList<>();
        HashSet<String> patientIds = new HashSet<>();

        patientNames.add("Aarav"); patientIds.add("P001");
        patientNames.add("Meera"); patientIds.add("P002");
        patientNames.add("Kabir"); patientIds.add("P003");

        System.out.println("Patients: " + patientNames + " | IDs: " + patientIds);
        System.out.println("Contains ID P002? " + patientIds.contains("P002"));

        patientNames.remove("Meera");
        patientIds.remove("P002");
        System.out.println("After removal -> Patients: " + patientNames + " | IDs: " + patientIds);
    }
}
```

**Output:**
```text
Patients: [Aarav, Meera, Kabir] | IDs: [P001, P002, P003]
Contains ID P002? true
After removal -> Patients: [Aarav, Kabir] | IDs: [P001, P003]
```

---

## Q13. Create an ArrayList<String> of five course names. Use ListIterator to display the list forward and backward, and demonstrate nextIndex() and previousIndex().

**Source Code (`Q13_ListIteratorReport.java`):**
```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;

public class Q13_ListIteratorReport {
    public static void main(String[] args) {
        ArrayList<String> courses = new ArrayList<>(Arrays.asList("Java", "DBMS", "OS", "CN", "AI"));
        ListIterator<String> it = courses.listIterator();

        System.out.println("Forward Traversal:");
        while (it.hasNext()) {
            System.out.println("Index " + it.nextIndex() + ": " + it.next());
        }

        System.out.println("Backward Traversal:");
        while (it.hasPrevious()) {
            System.out.println("Index " + it.previousIndex() + ": " + it.previous());
        }
    }
}
```

**Output:**
```text
Forward Traversal:
Index 0: Java
Index 1: DBMS
Index 2: OS
Index 3: CN
Index 4: AI
Backward Traversal:
Index 4: AI
Index 3: CN
Index 2: OS
Index 1: DBMS
Index 0: Java
```

---

## Q14. Create equivalent ArrayList and LinkedList programs. Perform insertion, deletion, get(), size() and iteration operations.

**Source Code (`Q14_ArrayListVsLinkedListLab.java`):**
```java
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
```

**Output:**
```text
ArrayList get(1): X | Size: 3
LinkedList get(1): X | Size: 3
ArrayList elements: X B 
LinkedList elements: X B 
```

---

## Q15. Create a student collection management program using ArrayList (insertion order), HashSet (unique IDs), TreeSet (sorted IDs), and ListIterator.

**Source Code (`Q15_MiniStudentCollectionManagement.java`):**
```java
import java.util.ArrayList;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.TreeSet;

public class Q15_MiniStudentCollectionManagement {
    public static void main(String[] args) {
        ArrayList<String> studentRecords = new ArrayList<>();
        HashSet<Integer> uniqueIds = new HashSet<>();
        TreeSet<Integer> sortedIds = new TreeSet<>();

        int[] ids = {104, 101, 103, 102};
        String[] names = {"Riya", "Avantika", "Tanisha", "Saanvi"};

        for (int i = 0; i < ids.length; i++) {
            if (uniqueIds.add(ids[i])) {
                sortedIds.add(ids[i]);
                studentRecords.add(ids[i] + " - " + names[i]);
            }
        }

        System.out.println("Total Students: " + studentRecords.size());
        System.out.println("Unique IDs (HashSet): " + uniqueIds);
        System.out.println("Sorted IDs (TreeSet): " + sortedIds);
        System.out.println("Search ID 101 exists: " + uniqueIds.contains(101));

        System.out.println("Forward Traversal (ArrayList via ListIterator):");
        ListIterator<String> it = studentRecords.listIterator();
        while (it.hasNext()) System.out.println("  " + it.next());

        System.out.println("Backward Traversal:");
        while (it.hasPrevious()) System.out.println("  " + it.previous());
    }
}
```

**Output:**
```text
Total Students: 4
Unique IDs (HashSet): [101, 102, 103, 104]
Sorted IDs (TreeSet): [101, 102, 103, 104]
Search ID 101 exists: true
Forward Traversal (ArrayList via ListIterator):
  104 - Riya
  101 - Avantika
  103 - Tanisha
  102 - Saanvi
Backward Traversal:
  102 - Saanvi
  103 - Tanisha
  101 - Avantika
  104 - Riya
```

---

