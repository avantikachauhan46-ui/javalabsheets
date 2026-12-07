# Lab Sheet 06 Exception Handling — Source Code & Output

## Q1. Write a Java program that accepts two integers from the user and divides the first number by the second number. Handle ArithmeticException when denominator is 0.

**Source Code (`Q01_ArithmeticException.java`):**
```java
import java.util.Scanner;

public class Q01_ArithmeticException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter numerator and denominator: ");
        int a = sc.nextInt(), b = sc.nextInt();
        try {
            System.out.println("Result: " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter numerator and denominator: 10 0
Error: Cannot divide by zero!
```

---

## Q2. Create an integer array containing 5 elements. Ask the user to enter an array index and handle invalid index.

**Source Code (`Q02_ArrayIndexOutOfBounds.java`):**
```java
import java.util.Scanner;

public class Q02_ArrayIndexOutOfBounds {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter index (0-4): ");
        int idx = sc.nextInt();
        try {
            System.out.println("Element: " + arr[idx]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index! Valid range is 0 to 4.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter index (0-4): 7
Error: Invalid array index! Valid range is 0 to 4.
```

---

## Q3. Store a number as a String and convert it into an integer using Integer.parseInt(). Handle NumberFormatException.

**Source Code (`Q03_NumberFormatException.java`):**
```java
public class Q03_NumberFormatException {
    public static void main(String[] args) {
        String input = "123abc";
        try {
            int num = Integer.parseInt(input);
            System.out.println("Parsed number: " + num);
        } catch (NumberFormatException e) {
            System.out.println("Error: '" + input + "' is not a valid integer.");
        }
    }
}
```

**Output:**
```text
Error: '123abc' is not a valid integer.
```

---

## Q4. Accept two numbers, perform division, access an array element by index, and handle ArithmeticException, ArrayIndexOutOfBoundsException, and NumberFormatException.

**Source Code (`Q04_MultipleCatchBlocks.java`):**
```java
import java.util.Scanner;

public class Q04_MultipleCatchBlocks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {5, 10, 15, 20, 25};
        try {
            System.out.print("Enter two numbers: ");
            int a = Integer.parseInt(sc.next());
            int b = Integer.parseInt(sc.next());
            System.out.println("Division: " + (a / b));

            System.out.print("Enter array index: ");
            int idx = Integer.parseInt(sc.next());
            System.out.println("Array value: " + arr[idx]);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: Division by zero.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: Index out of bounds.");
        } catch (NumberFormatException e) {
            System.out.println("Caught NumberFormatException: Please enter valid integers.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter two numbers: 20 5
Division: 4
Enter array index: 9
Caught ArrayIndexOutOfBoundsException: Index out of bounds.
```

---

## Q5. Accept two numbers and perform division. Use a finally block to display 'Program execution completed.'

**Source Code (`Q05_FinallyBlockDemo.java`):**
```java
import java.util.Scanner;

public class Q05_FinallyBlockDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter two numbers: ");
            int a = sc.nextInt(), b = sc.nextInt();
            System.out.println("Quotient: " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Exception: Division by zero.");
        } finally {
            System.out.println("Program execution completed.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter two numbers: 10 0
Exception: Division by zero.
Program execution completed.
```

---

## Q6. Accept a student's marks. If < 0 or > 100, explicitly generate an exception using throw.

**Source Code (`Q06_ThrowKeywordDemo.java`):**
```java
import java.util.Scanner;

public class Q06_ThrowKeywordDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student marks: ");
        int marks = sc.nextInt();
        try {
            if (marks < 0 || marks > 100) {
                throw new IllegalArgumentException("Marks must be between 0 and 100!");
            }
            System.out.println("Valid marks entered: " + marks);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter student marks: 105
Error: Marks must be between 0 and 100!
```

---

## Q7. Create checkAge(int age) declaring an exception using throws if age < 18, and handle it in main().

**Source Code (`Q07_ThrowsKeywordDemo.java`):**
```java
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
```

**Output:**
```text
Handled Exception: Age 16 is under 18. Not eligible.
```

---

## Q8. Write a Java program containing a try-catch block inside another try block (inner: array access, outer: division).

**Source Code (`Q08_NestedTryCatch.java`):**
```java
public class Q08_NestedTryCatch {
    public static void main(String[] args) {
        try {
            int a = 50, b = 5;
            System.out.println("Division result: " + (a / b));
            try {
                int[] arr = {1, 2, 3};
                System.out.println(arr[5]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Inner catch: Array index out of range.");
            }
        } catch (ArithmeticException e) {
            System.out.println("Outer catch: Cannot divide by zero.");
        }
    }
}
```

**Output:**
```text
Division result: 10
Inner catch: Array index out of range.
```

---

## Q9. Create method1(), method2(), method3() where method3() generates ArithmeticException and propagates to main().

**Source Code (`Q09_ExceptionPropagation.java`):**
```java
public class Q09_ExceptionPropagation {
    static void method3() {
        int res = 10 / 0; // Generates ArithmeticException
    }
    static void method2() {
        method3();
    }
    static void method1() {
        method2();
    }

    public static void main(String[] args) {
        try {
            method1();
        } catch (ArithmeticException e) {
            System.out.println("Caught propagated exception in main(): " + e);
        }
    }
}
```

**Output:**
```text
Caught propagated exception in main(): java.lang.ArithmeticException: / by zero
```

---

## Q10. Create a custom exception InvalidMarksException and throw it if marks are outside 0-100.

**Source Code (`Q10_CustomInvalidMarksException.java`):**
```java
import java.util.Scanner;

class InvalidMarksException extends Exception {
    public InvalidMarksException(String msg) { super(msg); }
}

public class Q10_CustomInvalidMarksException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();
        try {
            if (marks < 0 || marks > 100) {
                throw new InvalidMarksException("InvalidMarksException: Marks " + marks + " out of range (0-100).");
            }
            System.out.println("Marks recorded: " + marks);
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter marks (0-100): -5
InvalidMarksException: Marks -5 out of range (0-100).
```

---

## Q11. Simple bank withdrawal system with InsufficientBalanceException, negative check, NumberFormatException, and finally block.

**Source Code (`Q11_BankWithdrawalSystem.java`):**
```java
import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) { super(msg); }
}

public class Q11_BankWithdrawalSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter account balance: ");
            double balance = Double.parseDouble(sc.next());
            System.out.print("Enter withdrawal amount: ");
            double amount = Double.parseDouble(sc.next());

            if (amount < 0) {
                throw new IllegalArgumentException("Withdrawal amount cannot be negative.");
            }
            if (amount > balance) {
                throw new InsufficientBalanceException("Insufficient balance! Available: " + balance);
            }
            balance -= amount;
            System.out.println("Withdrawal successful. Remaining balance: " + balance);
        } catch (InsufficientBalanceException | IllegalArgumentException e) {
            System.out.println("Transaction Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Please enter numeric values.");
        } finally {
            System.out.println("Bank transaction completed.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter account balance: 5000
Enter withdrawal amount: 6500
Transaction Error: Insufficient balance! Available: 5000.0
Bank transaction completed.
```

---

## Q12. Hospital patient registration validating age (0-120) using InvalidPatientAgeException and handling NumberFormatException.

**Source Code (`Q12_HospitalPatientAgeValidation.java`):**
```java
import java.util.Scanner;

class InvalidPatientAgeException extends Exception {
    public InvalidPatientAgeException(String msg) { super(msg); }
}

public class Q12_HospitalPatientAgeValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter patient name: ");
            String name = sc.nextLine();
            System.out.print("Enter patient age: ");
            int age = Integer.parseInt(sc.nextLine());

            if (age < 0 || age > 120) {
                throw new InvalidPatientAgeException("Age " + age + " is invalid. Must be 0-120.");
            }
            System.out.println("Patient " + name + " (Age " + age + ") registered successfully.");
        } catch (InvalidPatientAgeException e) {
            System.out.println("Validation Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Age must be a valid integer.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter patient name: Aarav
Enter patient age: 135
Validation Error: Age 135 is invalid. Must be 0-120.
```

---

## Q13. Pharmaceutical drug dosage validation (1 mg - 1000 mg) using InvalidDosageException, NumberFormatException, and finally.

**Source Code (`Q13_DrugDosageValidation.java`):**
```java
import java.util.Scanner;

class InvalidDosageException extends Exception {
    public InvalidDosageException(String msg) { super(msg); }
}

public class Q13_DrugDosageValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Patient Name: ");
            String patient = sc.nextLine();
            System.out.print("Enter Drug Name: ");
            String drug = sc.nextLine();
            System.out.print("Enter Dosage (mg): ");
            double dosage = Double.parseDouble(sc.nextLine());

            if (dosage <= 0 || dosage > 1000) {
                throw new InvalidDosageException("Dosage " + dosage + "mg is unsafe! Allowed range: 1-1000 mg.");
            }
            System.out.println("Approved: " + dosage + "mg of " + drug + " for " + patient);
        } catch (InvalidDosageException e) {
            System.out.println("Dosage Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Dosage must be numeric.");
        } finally {
            System.out.println("Dosage validation is completed.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter Patient Name: Meera
Enter Drug Name: Paracetamol
Enter Dosage (mg): 1500
Dosage Error: Dosage 1500.0mg is unsafe! Allowed range: 1-1000 mg.
Dosage validation is completed.
```

---

## Q14. Online examination system validating marks (0-100) with InvalidExamMarksException, displaying PASS (>=40) or FAIL (<40), and finally.

**Source Code (`Q14_OnlineExaminationSystem.java`):**
```java
import java.util.Scanner;

class InvalidExamMarksException extends Exception {
    public InvalidExamMarksException(String msg) { super(msg); }
}

public class Q14_OnlineExaminationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter exam marks: ");
            double marks = Double.parseDouble(sc.next());

            if (marks < 0 || marks > 100) {
                throw new InvalidExamMarksException("Marks must be between 0 and 100.");
            }
            if (marks >= 40) System.out.println("Result: PASS");
            else System.out.println("Result: FAIL");
        } catch (InvalidExamMarksException e) {
            System.out.println("Exam Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Enter numeric marks.");
        } finally {
            System.out.println("Exam result processing completed.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter exam marks: 76
Result: PASS
Exam result processing completed.
```

---

## Q15. Pharmacy inventory system with InvalidQuantityException and InsufficientMedicineStockException, multiple catch blocks, and finally.

**Source Code (`Q15_PharmacyInventorySystem.java`):**
```java
import java.util.Scanner;

class InvalidQuantityException extends Exception {
    public InvalidQuantityException(String msg) { super(msg); }
}

class InsufficientMedicineStockException extends Exception {
    public InsufficientMedicineStockException(String msg) { super(msg); }
}

public class Q15_PharmacyInventorySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Medicine Name: ");
            String med = sc.nextLine();
            System.out.print("Enter Available Quantity: ");
            int avail = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Required Quantity: ");
            int req = Integer.parseInt(sc.nextLine());

            if (avail < 0 || req < 0) {
                throw new InvalidQuantityException("Quantities cannot be negative.");
            }
            if (req > avail) {
                throw new InsufficientMedicineStockException("Insufficient stock for " + med + ". Available: " + avail);
            }
            System.out.println("Dispensed " + req + " units of " + med + ". Remaining stock: " + (avail - req));
        } catch (InvalidQuantityException | InsufficientMedicineStockException e) {
            System.out.println("Inventory Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Quantities must be whole numbers.");
        } finally {
            System.out.println("Inventory transaction is completed.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter Medicine Name: Amoxicillin
Enter Available Quantity: 20
Enter Required Quantity: 25
Inventory Error: Insufficient stock for Amoxicillin. Available: 20
Inventory transaction is completed.
```

---

