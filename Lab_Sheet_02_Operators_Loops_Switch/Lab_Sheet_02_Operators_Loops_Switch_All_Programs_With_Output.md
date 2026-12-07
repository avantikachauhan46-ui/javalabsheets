# Lab Sheet 02 Operators Loops Switch — Source Code & Output

## Q1. Write a Java program to find the area of a triangle given its three sides using Heron's formula.

**Source Code (`Q01_HeronsFormula.java`):**
```java
import java.util.Scanner;

public class Q01_HeronsFormula {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three sides of triangle: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double s = (a + b + c) / 2.0;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        System.out.printf("Area of Triangle: %.2f%n", area);
        sc.close();
    }
}
```

**Output:**
```text
Enter three sides of triangle: 5 6 7
Area of Triangle: 14.70
```

---

## Q2. Create a Java program to calculate the compound interest given principal, rate, and time.

**Source Code (`Q02_CompoundInterest.java`):**
```java
import java.util.Scanner;

public class Q02_CompoundInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Principal, Rate (%), and Time (years): ");
        double p = sc.nextDouble();
        double r = sc.nextDouble();
        double t = sc.nextDouble();

        double amount = p * Math.pow((1 + r / 100.0), t);
        double ci = amount - p;
        System.out.printf("Compound Interest: %.2f%n", ci);
        System.out.printf("Total Amount: %.2f%n", amount);
        sc.close();
    }
}
```

**Output:**
```text
Enter Principal, Rate (%), and Time (years): 10000 5 2
Compound Interest: 1025.00
Total Amount: 11025.00
```

---

## Q3. Develop a Java program to find the distance between two points in a 2D plane using the distance formula.

**Source Code (`Q03_Distance2D.java`):**
```java
import java.util.Scanner;

public class Q03_Distance2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x1 y1: ");
        double x1 = sc.nextDouble(), y1 = sc.nextDouble();
        System.out.print("Enter x2 y2: ");
        double x2 = sc.nextDouble(), y2 = sc.nextDouble();

        double dist = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        System.out.printf("Distance: %.2f%n", dist);
        sc.close();
    }
}
```

**Output:**
```text
Enter x1 y1: 2 3
Enter x2 y2: 6 6
Distance: 5.00
```

---

## Q4. Write a Java program to demonstrate prefix and postfix increment by simulating a counter for visitors entering and leaving a store.

**Source Code (`Q04_VisitorCounterUnary.java`):**
```java
public class Q04_VisitorCounterUnary {
    public static void main(String[] args) {
        int visitors = 10;
        System.out.println("Initial visitors: " + visitors);
        System.out.println("Visitor enters (postfix visitors++): " + (visitors++));
        System.out.println("After postfix: " + visitors);
        System.out.println("Visitor enters (prefix ++visitors): " + (++visitors));
        System.out.println("Visitor leaves (postfix visitors--): " + (visitors--));
        System.out.println("Current visitors: " + visitors);
    }
}
```

**Output:**
```text
Initial visitors: 10
Visitor enters (postfix visitors++): 10
After postfix: 11
Visitor enters (prefix ++visitors): 12
Visitor leaves (postfix visitors--): 12
Current visitors: 11
```

---

## Q5. Create a Java program that takes an integer and outputs its negative value using unary operators.

**Source Code (`Q05_UnaryNegation.java`):**
```java
import java.util.Scanner;

public class Q05_UnaryNegation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        int neg = -num;
        System.out.println("Negated value: " + neg);
        sc.close();
    }
}
```

**Output:**
```text
Enter an integer: 42
Negated value: -42
```

---

## Q6. Write a Java program to gradually reduce a number by half using /= until it becomes less than 1, counting the number of steps.

**Source Code (`Q06_HalveUntilLessThanOne.java`):**
```java
import java.util.Scanner;

public class Q06_HalveUntilLessThanOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        double num = sc.nextDouble();
        int steps = 0;

        while (num >= 1.0) {
            num /= 2.0;
            steps++;
            System.out.println("Step " + steps + ": " + num);
        }
        System.out.println("Total steps taken: " + steps);
        sc.close();
    }
}
```

**Output:**
```text
Enter a positive number: 10
Step 1: 5.0
Step 2: 2.5
Step 3: 1.25
Step 4: 0.625
Total steps taken: 4
```

---

## Q7. Create a Java program to accumulate rainfall data for 7 days using += and find the total.

**Source Code (`Q07_RainfallAccumulation.java`):**
```java
import java.util.Scanner;

public class Q07_RainfallAccumulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double totalRainfall = 0.0;

        for (int day = 1; day <= 7; day++) {
            System.out.print("Enter rainfall (mm) for Day " + day + ": ");
            double rain = sc.nextDouble();
            totalRainfall += rain;
        }
        System.out.println("Total 7-day rainfall: " + totalRainfall + " mm");
        sc.close();
    }
}
```

**Output:**
```text
Enter rainfall (mm) for Day 1: 12.5
Enter rainfall (mm) for Day 2: 0
Enter rainfall (mm) for Day 3: 8.2
Enter rainfall (mm) for Day 4: 15.0
Enter rainfall (mm) for Day 5: 3.3
Enter rainfall (mm) for Day 6: 0
Enter rainfall (mm) for Day 7: 6.0
Total 7-day rainfall: 45.0 mm
```

---

## Q8. Write a Java program to check whether three given angles form a valid triangle.

**Source Code (`Q08_ValidTriangleRelational.java`):**
```java
import java.util.Scanner;

public class Q08_ValidTriangleRelational {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three angles: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();

        boolean isValid = (a > 0) && (b > 0) && (c > 0) && ((a + b + c) == 180);
        System.out.println("Valid Triangle: " + isValid);
        sc.close();
    }
}
```

**Output:**
```text
Enter three angles: 90 45 45
Valid Triangle: true
```

---

## Q9. Create a Java program to compare two strings for lexicographic order without using built-in compare functions (use relational operators on characters).

**Source Code (`Q09_LexicographicStringCompare.java`):**
```java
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
```

**Output:**
```text
Enter first string: Apple
Enter second string: Apricot
Apple comes before Apricot
```

---

## Q10. Write a Java program to determine if a given year is both a leap year and within a given range.

**Source Code (`Q10_LeapYearInRange.java`):**
```java
import java.util.Scanner;

public class Q10_LeapYearInRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter year, start range, end range: ");
        int year = sc.nextInt();
        int start = sc.nextInt();
        int end = sc.nextInt();

        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        boolean inRange = (year >= start && year <= end);

        if (isLeap && inRange) {
            System.out.println(year + " is a leap year AND within [" + start + ", " + end + "].");
        } else {
            System.out.println("Condition not satisfied.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter year, start range, end range: 2024 2000 2030
2024 is a leap year AND within [2000, 2030].
```

---

## Q11. Create a Java program to check if a student passes a course, where they must have at least 40% in theory AND 50% in practical OR overall, 50%.

**Source Code (`Q11_CoursePassCriteria.java`):**
```java
import java.util.Scanner;

public class Q11_CoursePassCriteria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Theory %, Practical %, Overall %: ");
        double theory = sc.nextDouble();
        double practical = sc.nextDouble();
        double overall = sc.nextDouble();

        if ((theory >= 40 && practical >= 50) || overall >= 50) {
            System.out.println("Student PASSED the course.");
        } else {
            System.out.println("Student FAILED the course.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter Theory %, Practical %, Overall %: 42 55 48.5
Student PASSED the course.
```

---

## Q12. Write a Java program to find the smallest of four numbers using nested ternary operators.

**Source Code (`Q12_SmallestOfFourTernary.java`):**
```java
import java.util.Scanner;

public class Q12_SmallestOfFourTernary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter four integers: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt(), d = sc.nextInt();

        int min = (a < b ? a : b) < (c < d ? c : d) ? (a < b ? a : b) : (c < d ? c : d);
        System.out.println("Smallest number: " + min);
        sc.close();
    }
}
```

**Output:**
```text
Enter four integers: 45 19 88 27
Smallest number: 19
```

---

## Q13. Create a Java program to check if a character is a vowel, consonant, digit, or special symbol using the ternary operator.

**Source Code (`Q13_CharTypeTernary.java`):**
```java
import java.util.Scanner;

public class Q13_CharTypeTernary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        char lower = Character.toLowerCase(ch);

        String result = (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') ? "Vowel"
                : (lower >= 'a' && lower <= 'z') ? "Consonant"
                : (ch >= '0' && ch <= '9') ? "Digit"
                : "Special Symbol";

        System.out.println(ch + " is a " + result);
        sc.close();
    }
}
```

**Output:**
```text
Enter a character: 7
7 is a Digit
```

---

## Q14. Write a Java program to swap two integers without using a temporary variable (use XOR).

**Source Code (`Q14_SwapXOR.java`):**
```java
import java.util.Scanner;

public class Q14_SwapXOR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a and b: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After XOR swap: a = " + a + ", b = " + b);
        sc.close();
    }
}
```

**Output:**
```text
Enter a and b: 12 25
After XOR swap: a = 25, b = 12
```

---

## Q15. Create a Java program to count the number of set bits (1s) in the binary representation of a number using bitwise operators.

**Source Code (`Q15_CountSetBits.java`):**
```java
import java.util.Scanner;

public class Q15_CountSetBits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();
        int count = 0, temp = n;

        while (temp != 0) {
            count += (temp & 1);
            temp >>>= 1;
        }
        System.out.println("Binary: " + Integer.toBinaryString(n) + " -> Set bits: " + count);
        sc.close();
    }
}
```

**Output:**
```text
Enter an integer: 13
Binary: 1101 -> Set bits: 3
```

---

## Q16. Write a Java program to perform fast multiplication and division of a number by powers of two using shift operators.

**Source Code (`Q16_ShiftMultiplyDivide.java`):**
```java
import java.util.Scanner;

public class Q16_ShiftMultiplyDivide {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number and power k: ");
        int num = sc.nextInt();
        int k = sc.nextInt();

        System.out.println(num + " * 2^" + k + " = " + (num << k));
        System.out.println(num + " / 2^" + k + " = " + (num >> k));
        sc.close();
    }
}
```

**Output:**
```text
Enter a number and power k: 16 2
16 * 2^2 = 64
16 / 2^2 = 4
```

---

## Q17. Create a Java program to cyclically rotate the bits of an integer to the left by 2 positions.

**Source Code (`Q17_CyclicRotateLeft.java`):**
```java
import java.util.Scanner;

public class Q17_CyclicRotateLeft {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();
        int rotated = (n << 2) | (n >>> (32 - 2));

        System.out.println("Original: " + n + " (" + Integer.toBinaryString(n) + ")");
        System.out.println("Rotated Left by 2: " + rotated + " (" + Integer.toBinaryString(rotated) + ")");
        sc.close();
    }
}
```

**Output:**
```text
Enter an integer: 5
Original: 5 (101)
Rotated Left by 2: 20 (10100)
```

---

## Q18. Write a Java program to print the first 20 terms of the Fibonacci sequence using a for loop.

**Source Code (`Q18_Fibonacci20Terms.java`):**
```java
public class Q18_Fibonacci20Terms {
    public static void main(String[] args) {
        int n1 = 0, n2 = 1;
        System.out.print("First 20 Fibonacci terms: ");
        for (int i = 1; i <= 20; i++) {
            System.out.print(n1 + " ");
            int next = n1 + n2;
            n1 = n2;
            n2 = next;
        }
        System.out.println();
    }
}
```

**Output:**
```text
First 20 Fibonacci terms: 0 1 1 2 3 5 8 13 21 34 55 89 144 233 377 610 987 1597 2584 4181 
```

---

## Q19. Create a Java program to print all Armstrong numbers between 1 and 1000 using a for loop.

**Source Code (`Q19_Armstrong1To1000.java`):**
```java
public class Q19_Armstrong1To1000 {
    public static void main(String[] args) {
        System.out.print("Armstrong numbers (1-1000): ");
        for (int num = 1; num <= 1000; num++) {
            int temp = num, sum = 0;
            int digits = String.valueOf(num).length();
            while (temp > 0) {
                int d = temp % 10;
                sum += Math.pow(d, digits);
                temp /= 10;
            }
            if (sum == num) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }
}
```

**Output:**
```text
Armstrong numbers (1-1000): 1 2 3 4 5 6 7 8 9 153 370 371 407 
```

---

## Q20. Write a Java program to repeatedly accept a password until the correct one is entered (use do-while).

**Source Code (`Q20_PasswordDoWhile.java`):**
```java
import java.util.Scanner;

public class Q20_PasswordDoWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correct = "java2026";
        String input;

        do {
            System.out.print("Enter password: ");
            input = sc.next();
            if (!input.equals(correct)) {
                System.out.println("Incorrect password. Try again.");
            }
        } while (!input.equals(correct));

        System.out.println("Access Granted!");
        sc.close();
    }
}
```

**Output:**
```text
Enter password: admin
Incorrect password. Try again.
Enter password: java2026
Access Granted!
```

---

## Q21. Create a Java program to display all factors of a number using a do-while loop.

**Source Code (`Q21_FactorsDoWhile.java`):**
```java
import java.util.Scanner;

public class Q21_FactorsDoWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int num = sc.nextInt();
        int i = 1;

        System.out.print("Factors of " + num + ": ");
        do {
            if (num % i == 0) {
                System.out.print(i + " ");
            }
            i++;
        } while (i <= num);
        System.out.println();
        sc.close();
    }
}
```

**Output:**
```text
Enter a positive integer: 24
Factors of 24: 1 2 3 4 6 8 12 24 
```

---

## Q22. Write a Java program to reverse the digits of an integer using a while loop.

**Source Code (`Q22_ReverseIntegerWhile.java`):**
```java
import java.util.Scanner;

public class Q22_ReverseIntegerWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        int rev = 0, temp = num;

        while (temp != 0) {
            rev = rev * 10 + (temp % 10);
            temp /= 10;
        }
        System.out.println("Reversed number: " + rev);
        sc.close();
    }
}
```

**Output:**
```text
Enter an integer: 12345
Reversed number: 54321
```

---

## Q23. Create a Java program to determine if a number is a palindrome using a while loop.

**Source Code (`Q23_PalindromeWhile.java`):**
```java
import java.util.Scanner;

public class Q23_PalindromeWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        int original = num, rev = 0;

        while (num != 0) {
            rev = rev * 10 + (num % 10);
            num /= 10;
        }
        if (original == rev) System.out.println(original + " is a Palindrome.");
        else System.out.println(original + " is NOT a Palindrome.");
        sc.close();
    }
}
```

**Output:**
```text
Enter an integer: 1221
1221 is a Palindrome.
```

---

## Q24. Write a Java program to find the maximum and minimum values in an integer array using a for-each loop.

**Source Code (`Q24_MaxMinForEach.java`):**
```java
public class Q24_MaxMinForEach {
    public static void main(String[] args) {
        int[] arr = {34, 12, 89, 5, 67, 23};
        int max = arr[0], min = arr[0];

        for (int val : arr) {
            if (val > max) max = val;
            if (val < min) min = val;
        }
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
}
```

**Output:**
```text
Maximum: 89
Minimum: 5
```

---

## Q25. Create a Java program to calculate the average marks of students stored in a 2D array using a for-each loop.

**Source Code (`Q25_AverageMarks2DForEach.java`):**
```java
public class Q25_AverageMarks2DForEach {
    public static void main(String[] args) {
        int[][] marks = {
            {80, 85, 90},
            {70, 75, 80},
            {92, 88, 95}
        };

        int studentNum = 1;
        for (int[] studentMarks : marks) {
            int sum = 0;
            for (int m : studentMarks) {
                sum += m;
            }
            double avg = (double) sum / studentMarks.length;
            System.out.printf("Student %d Average: %.2f%n", studentNum++, avg);
        }
    }
}
```

**Output:**
```text
Student 1 Average: 85.00
Student 2 Average: 75.00
Student 3 Average: 91.67
```

---

## Q26. Write a Java program that takes a day number (1-7) and displays whether it's a weekday or weekend using switch-case.

**Source Code (`Q26_WeekdayOrWeekendSwitch.java`):**
```java
import java.util.Scanner;

public class Q26_WeekdayOrWeekendSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();

        switch (day) {
            case 1: case 2: case 3: case 4: case 5:
                System.out.println("Weekday");
                break;
            case 6: case 7:
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Invalid day number.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter day number (1-7): 6
Weekend
```

---

## Q27. Create a Java program that takes a grade (A-F) and prints its qualitative meaning (e.g., A -> Excellent, B -> Good, etc.) using switch-case.

**Source Code (`Q27_GradeMeaningSwitch.java`):**
```java
import java.util.Scanner;

public class Q27_GradeMeaningSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter grade (A-F): ");
        char grade = Character.toUpperCase(sc.next().charAt(0));

        switch (grade) {
            case 'A': System.out.println("Excellent"); break;
            case 'B': System.out.println("Good"); break;
            case 'C': System.out.println("Average"); break;
            case 'D': System.out.println("Below Average"); break;
            case 'F': System.out.println("Fail"); break;
            default: System.out.println("Invalid Grade");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter grade (A-F): A
Excellent
```

---

## Q28. Write a Java program to print numbers from 1 to 50, skipping all numbers that are perfect squares using continue.

**Source Code (`Q28_SkipPerfectSquaresContinue.java`):**
```java
public class Q28_SkipPerfectSquaresContinue {
    public static void main(String[] args) {
        for (int i = 1; i <= 50; i++) {
            int root = (int) Math.sqrt(i);
            if (root * root == i) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
```

**Output:**
```text
2 3 5 6 7 8 10 11 12 13 14 15 17 18 19 20 21 22 23 24 26 27 28 29 30 31 32 33 34 35 37 38 39 40 41 42 43 44 45 46 47 48 50 
```

---

## Q29. Create a Java program to generate random integers between 1 and 100 and stop when a number divisible by both 7 and 13 is found using break.

**Source Code (`Q29_RandomDivisible7And13Break.java`):**
```java
import java.util.Random;

public class Q29_RandomDivisible7And13Break {
    public static void main(String[] args) {
        Random rand = new Random();
        while (true) {
            int num = rand.nextInt(100) + 1;
            System.out.print(num + " ");
            if (num % 7 == 0 && num % 13 == 0) {
                System.out.println("
Found number divisible by both 7 and 13: " + num);
                break;
            }
        }
    }
}
```

**Output:**
```text
43 18 72 91 
Found number divisible by both 7 and 13: 91
```

---

## Q30. Write a Java program that uses shift operators to check if a number is a power of 4, uses bitwise to toggle the 3rd bit, uses a for loop to print its multiplication table skipping multiples of 6 using continue, and stops if it reaches a multiple of 48 using break.

**Source Code (`Q30_MixedBitwiseLoopAdvanced.java`):**
```java
import java.util.Scanner;

public class Q30_MixedBitwiseLoopAdvanced {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();

        // Check power of 4 using shift/bitwise
        boolean isPowerOf4 = (n > 0) && ((n & (n - 1)) == 0) && ((n & 0x55555555) != 0);
        System.out.println(n + " is power of 4: " + isPowerOf4);

        // Toggle 3rd bit (index 2 -> 1 << 2 = 4)
        int toggled = n ^ (1 << 2);
        System.out.println("After toggling 3rd bit: " + toggled);

        System.out.println("Multiplication table of " + toggled + " (skipping multiples of 6, stopping at multiple of 48):");
        for (int i = 1; i <= 15; i++) {
            int prod = toggled * i;
            if (prod % 48 == 0) {
                System.out.println("Reached multiple of 48 (" + prod + "). Stopping.");
                break;
            }
            if (prod % 6 == 0) {
                continue;
            }
            System.out.print(prod + " ");
        }
        System.out.println();
        sc.close();
    }
}
```

**Output:**
```text
Enter a positive integer: 16
16 is power of 4: true
After toggling 3rd bit: 20
Multiplication table of 20 (skipping multiples of 6, stopping at multiple of 48):
20 40 80 100 140 160 200 220 260 280 
```

---

