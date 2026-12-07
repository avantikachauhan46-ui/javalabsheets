# Lab Sheet 08 Generics — Source Code & Output

## Q1. Create a generic class Box<T> that stores one value. Create objects for Integer, String and Double and display all three values.

**Source Code (`Q01_GenericBox.java`):**
```java
class Box<T> {
    private T value;
    public Box(T value) { this.value = value; }
    public T getValue() { return value; }
}

public class Q01_GenericBox {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>(100);
        Box<String> strBox = new Box<>("Java Generics");
        Box<Double> dblBox = new Box<>(99.95);

        System.out.println("Integer Box: " + intBox.getValue());
        System.out.println("String Box: " + strBox.getValue());
        System.out.println("Double Box: " + dblBox.getValue());
    }
}
```

**Output:**
```text
Integer Box: 100
String Box: Java Generics
Double Box: 99.95
```

---

## Q2. Create a generic class Result<T> that stores marks. Create Result<Integer> and Result<Double> objects and display the marks.

**Source Code (`Q02_GenericResult.java`):**
```java
class Result<T> {
    private T marks;
    public Result(T marks) { this.marks = marks; }
    public void display() { System.out.println("Marks: " + marks); }
}

public class Q02_GenericResult {
    public static void main(String[] args) {
        Result<Integer> r1 = new Result<>(88);
        Result<Double> r2 = new Result<>(91.75);
        r1.display();
        r2.display();
    }
}
```

**Output:**
```text
Marks: 88
Marks: 91.75
```

---

## Q3. Create a generic class Student<T> where T represents the student ID. Create a Student<Integer> object and display the ID.

**Source Code (`Q03_GenericStudentId.java`):**
```java
class StudentGen<T> {
    private T studentId;
    public StudentGen(T studentId) { this.studentId = studentId; }
    public T getStudentId() { return studentId; }
}

public class Q03_GenericStudentId {
    public static void main(String[] args) {
        StudentGen<Integer> s = new StudentGen<>(25870011);
        System.out.println("Student ID: " + s.getStudentId());
    }
}
```

**Output:**
```text
Student ID: 25870011
```

---

## Q4. Create Pair<T, U> to store Employee ID and Employee Name using Integer and String.

**Source Code (`Q04_GenericPairEmployee.java`):**
```java
class Pair<T, U> {
    T key;
    U value;
    public Pair(T key, U value) { this.key = key; this.value = value; }
    public void show() { System.out.println("Employee ID: " + key + " | Name: " + value); }
}

public class Q04_GenericPairEmployee {
    public static void main(String[] args) {
        Pair<Integer, String> emp = new Pair<>(101, "Avantika Chauhan");
        emp.show();
    }
}
```

**Output:**
```text
Employee ID: 101 | Name: Avantika Chauhan
```

---

## Q5. Create a generic class with two type parameters to store Product ID and Product Price. Create at least three product objects.

**Source Code (`Q05_ProductPair.java`):**
```java
class ProductPair<K, V> {
    K productId;
    V price;
    public ProductPair(K productId, V price) { this.productId = productId; this.price = price; }
    public void display() { System.out.println("Product ID: " + productId + " | Price: Rs." + price); }
}

public class Q05_ProductPair {
    public static void main(String[] args) {
        ProductPair<Integer, Double> p1 = new ProductPair<>(1, 499.99);
        ProductPair<String, Integer> p2 = new ProductPair<>("SKU-202", 1200);
        ProductPair<Integer, Double> p3 = new ProductPair<>(3, 850.50);

        p1.display();
        p2.display();
        p3.display();
    }
}
```

**Output:**
```text
Product ID: 1 | Price: Rs.499.99
Product ID: SKU-202 | Price: Rs.1200
Product ID: 3 | Price: Rs.850.5
```

---

## Q6. Create Employee<T, U> where T represents Employee ID and U represents Employee Name. Add a display() method.

**Source Code (`Q06_GenericEmployeeDisplay.java`):**
```java
class EmployeeGen<T, U> {
    T empId;
    U empName;
    public EmployeeGen(T empId, U empName) { this.empId = empId; this.empName = empName; }
    public void display() { System.out.println("ID: " + empId + ", Name: " + empName); }
}

public class Q06_GenericEmployeeDisplay {
    public static void main(String[] args) {
        EmployeeGen<Integer, String> e1 = new EmployeeGen<>(501, "Aniket");
        e1.display();
    }
}
```

**Output:**
```text
ID: 501, Name: Aniket
```

---

## Q7. Create a generic method display() that can display Integer, Double, String and Character values.

**Source Code (`Q07_GenericMethodDisplay.java`):**
```java
public class Q07_GenericMethodDisplay {
    public static <T> void display(T element) {
        System.out.println("Value: " + element + " (" + element.getClass().getSimpleName() + ")");
    }

    public static void main(String[] args) {
        display(42);
        display(3.14);
        display("COER University");
        display('A');
    }
}
```

**Output:**
```text
Value: 42 (Integer)
Value: 3.14 (Double)
Value: COER University (String)
Value: A (Character)
```

---

## Q8. Create a generic method that accepts three values of the same type and displays them. Test using Integers, Strings and Doubles.

**Source Code (`Q08_GenericMethodThreeValues.java`):**
```java
public class Q08_GenericMethodThreeValues {
    public static <T> void printThree(T a, T b, T c) {
        System.out.println(a + ", " + b + ", " + c);
    }

    public static void main(String[] args) {
        printThree(10, 20, 30);
        printThree("Java", "Python", "C++");
        printThree(1.5, 2.5, 3.5);
    }
}
```

**Output:**
```text
10, 20, 30
Java, Python, C++
1.5, 2.5, 3.5
```

---

## Q9. Create an ArrayList<Integer>. Add 10 numbers and display them using a loop.

**Source Code (`Q09_GenericArrayListTenNumbers.java`):**
```java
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
```

**Output:**
```text
ArrayList elements: 10 20 30 40 50 60 70 80 90 100 
```

---

## Q10. Create an ArrayList<String> containing five student names. Perform add(), get(), set(), remove() and size().

**Source Code (`Q10_GenericStringListOps.java`):**
```java
import java.util.ArrayList;

public class Q10_GenericStringListOps {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Avantika");
        students.add("Saanvi");
        students.add("Riya");
        students.add("Tanisha");
        students.add("Vanshika");

        System.out.println("Initial List: " + students);
        System.out.println("Element at index 1 (get): " + students.get(1));
        students.set(2, "Aayushi");
        System.out.println("After set(2, 'Aayushi'): " + students);
        students.remove(3);
        System.out.println("After remove(3): " + students);
        System.out.println("Current Size: " + students.size());
    }
}
```

**Output:**
```text
Initial List: [Avantika, Saanvi, Riya, Tanisha, Vanshika]
Element at index 1 (get): Saanvi
After set(2, 'Aayushi'): [Avantika, Saanvi, Aayushi, Tanisha, Vanshika]
After remove(3): [Avantika, Saanvi, Aayushi, Vanshika]
Current Size: 4
```

---

## Q11. Create ArrayList<Integer> containing ten numbers. Ask the user for a number and use contains() to check existence.

**Source Code (`Q11_SearchGenericList.java`):**
```java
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
```

**Output:**
```text
Enter number to search: 33
33 exists in the list.
```

---

## Q12. Create Container<T> with add() and get() methods. Test it using Integer, String and Double.

**Source Code (`Q12_GenericContainer.java`):**
```java
class Container<T> {
    private T item;
    public void add(T item) { this.item = item; }
    public T get() { return item; }
}

public class Q12_GenericContainer {
    public static void main(String[] args) {
        Container<Integer> c1 = new Container<>(); c1.add(555);
        Container<String> c2 = new Container<>(); c2.add("Container Item");
        Container<Double> c3 = new Container<>(); c3.add(45.67);

        System.out.println(c1.get() + " | " + c2.get() + " | " + c3.get());
    }
}
```

**Output:**
```text
555 | Container Item | 45.67
```

---

## Q13. Create Student<T, U, V> where T = ID, U = Name and V = Marks. Create at least three student objects.

**Source Code (`Q13_GenericThreeParametersStudent.java`):**
```java
class StudentRecord<T, U, V> {
    T id; U name; V marks;
    public StudentRecord(T id, U name, V marks) { this.id = id; this.name = name; this.marks = marks; }
    public void display() { System.out.println("ID: " + id + " | Name: " + name + " | Marks: " + marks); }
}

public class Q13_GenericThreeParametersStudent {
    public static void main(String[] args) {
        StudentRecord<Integer, String, Double> s1 = new StudentRecord<>(11, "Avantika", 94.5);
        StudentRecord<Integer, String, Double> s2 = new StudentRecord<>(12, "Saanvi", 89.0);
        StudentRecord<Integer, String, Double> s3 = new StudentRecord<>(22, "Tanisha", 91.2);

        s1.display();
        s2.display();
        s3.display();
    }
}
```

**Output:**
```text
ID: 11 | Name: Avantika | Marks: 94.5
ID: 12 | Name: Saanvi | Marks: 89.0
ID: 22 | Name: Tanisha | Marks: 91.2
```

---

## Q14. Create an ArrayList<T> and a generic method that displays all elements of the list. Test with ArrayList<Integer> and ArrayList<String>.

**Source Code (`Q14_GenericMethodArrayList.java`):**
```java
import java.util.ArrayList;
import java.util.Arrays;

public class Q14_GenericMethodArrayList {
    public static <T> void printList(ArrayList<T> list) {
        for (T item : list) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ArrayList<Integer> intList = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        ArrayList<String> strList = new ArrayList<>(Arrays.asList("COER", "Roorkee", "BCA"));

        printList(intList);
        printList(strList);
    }
}
```

**Output:**
```text
1 2 3 4 5 
COER Roorkee BCA 
```

---

## Q15. Create a mini student management program using Student<T, U, V>, ArrayList, add(), get(), size(), contains(), loops, and type safety.

**Source Code (`Q15_MiniGenericStudentManagement.java`):**
```java
import java.util.ArrayList;
import java.util.Objects;

class ManagedStudent<T, U, V> {
    private T id;
    private U name;
    private V marks;

    public ManagedStudent(T id, U name, V marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public T getId() { return id; }
    public U getName() { return name; }
    public V getMarks() { return marks; }

    @Override
    public String toString() {
        return "Student[ID=" + id + ", Name=" + name + ", Marks=" + marks + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ManagedStudent)) return false;
        ManagedStudent<?, ?, ?> that = (ManagedStudent<?, ?, ?>) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name);
    }
}

public class Q15_MiniGenericStudentManagement {
    public static void main(String[] args) {
        ArrayList<ManagedStudent<Integer, String, Double>> roster = new ArrayList<>();

        roster.add(new ManagedStudent<>(11, "Avantika Chauhan", 95.0));
        roster.add(new ManagedStudent<>(12, "Saanvi Chauhan", 88.5));
        roster.add(new ManagedStudent<>(22, "Tanisha Bhardwaj", 91.0));
        roster.add(new ManagedStudent<>(26, "Vanshika Gulati", 87.5));
        roster.add(new ManagedStudent<>(76, "Riya Sharma", 90.0));

        System.out.println("=== All Students (" + roster.size() + ") ===");
        for (int i = 0; i < roster.size(); i++) {
            System.out.println(roster.get(i));
        }

        ManagedStudent<Integer, String, Double> searchTarget = new ManagedStudent<>(11, "Avantika Chauhan", 95.0);
        System.out.println("
Contains Avantika Chauhan? " + roster.contains(searchTarget));
    }
}
```

**Output:**
```text
=== All Students (5) ===
Student[ID=11, Name=Avantika Chauhan, Marks=95.0]
Student[ID=12, Name=Saanvi Chauhan, Marks=88.5]
Student[ID=22, Name=Tanisha Bhardwaj, Marks=91.0]
Student[ID=26, Name=Vanshika Gulati, Marks=87.5]
Student[ID=76, Name=Riya Sharma, Marks=90.0]

Contains Avantika Chauhan? true
```

---

