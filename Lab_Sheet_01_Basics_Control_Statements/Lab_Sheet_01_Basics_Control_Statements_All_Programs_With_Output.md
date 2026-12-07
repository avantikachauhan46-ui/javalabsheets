# Lab Sheet 01 Basics Control Statements — Source Code & Output

## Q1. Write a Java program to display your name, age, and college name using variables of appropriate data types.

**Source Code (`Q01_DisplayDetails.java`):**
```java
public class Q01_DisplayDetails {
    public static void main(String[] args) {
        String name = "Avantika Chauhan";
        int age = 20;
        String college = "COER University";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("College: " + college);
    }
}
```

**Output:**
```text
Name: Avantika Chauhan
Age: 20
College: COER University
```

---

## Q2. Input two integers and print the result of all arithmetic operations (addition, subtraction, multiplication, division, and modulus).

**Source Code (`Q02_ArithmeticOperations.java`):**
```java
import java.util.Scanner;

public class Q02_ArithmeticOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));
        sc.close();
    }
}
```

**Output:**
```text
Enter two integers: 20 6
Addition: 26
Subtraction: 14
Multiplication: 120
Division: 3
Modulus: 2
```

---

## Q3. Write a Java program to check whether a given number is even or odd using the modulus operator and if-else.

**Source Code (`Q03_EvenOrOdd.java`):**
```java
import java.util.Scanner;

public class Q03_EvenOrOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + " is Even.");
        } else {
            System.out.println(num + " is Odd.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter a number: 14
14 is Even.
```

---

## Q4. Write a program to demonstrate the use of relational operators by comparing two numbers.

**Source Code (`Q04_RelationalOperators.java`):**
```java
import java.util.Scanner;

public class Q04_RelationalOperators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println(a + " == " + b + " : " + (a == b));
        System.out.println(a + " != " + b + " : " + (a != b));
        System.out.println(a + " > " + b + "  : " + (a > b));
        System.out.println(a + " < " + b + "  : " + (a < b));
        System.out.println(a + " >= " + b + " : " + (a >= b));
        System.out.println(a + " <= " + b + " : " + (a <= b));
        sc.close();
    }
}
```

**Output:**
```text
Enter two numbers: 15 25
15 == 25 : false
15 != 25 : true
15 > 25  : false
15 < 25  : true
15 >= 25 : false
15 <= 25 : true
```

---

## Q5. Accept a floating-point number and convert it explicitly to an integer. Print both the original and the converted values.

**Source Code (`Q05_ExplicitTypeCasting.java`):**
```java
import java.util.Scanner;

public class Q05_ExplicitTypeCasting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a floating-point number: ");
        double original = sc.nextDouble();
        int converted = (int) original;

        System.out.println("Original double value: " + original);
        System.out.println("Converted int value: " + converted);
        sc.close();
    }
}
```

**Output:**
```text
Enter a floating-point number: 45.89
Original double value: 45.89
Converted int value: 45
```

---

## Q6. Write a program to accept a character and print its ASCII value.

**Source Code (`Q06_AsciiValue.java`):**
```java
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
```

**Output:**
```text
Enter a character: A
ASCII value of 'A' is: 65
```

---

## Q7. Input a number and check if it is divisible by both 3 and 5 using logical operators.

**Source Code (`Q07_DivisibleBy3And5.java`):**
```java
import java.util.Scanner;

public class Q07_DivisibleBy3And5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 3 == 0 && num % 5 == 0) {
            System.out.println(num + " is divisible by both 3 and 5.");
        } else {
            System.out.println(num + " is NOT divisible by both 3 and 5.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter a number: 30
30 is divisible by both 3 and 5.
```

---

## Q8. Input a character and check whether it is a vowel or a consonant using if-else.

**Source Code (`Q08_VowelOrConsonant.java`):**
```java
import java.util.Scanner;

public class Q08_VowelOrConsonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an alphabet: ");
        char ch = Character.toLowerCase(sc.next().charAt(0));

        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            System.out.println(ch + " is a Vowel.");
        } else if (ch >= 'a' && ch <= 'z') {
            System.out.println(ch + " is a Consonant.");
        } else {
            System.out.println("Not a valid alphabet.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter an alphabet: E
e is a Vowel.
```

---

## Q9. Input marks of three subjects, calculate total and percentage, and print pass/fail using if-else (passing criteria: >=40% in all subjects).

**Source Code (`Q09_MarksPassFail.java`):**
```java
import java.util.Scanner;

public class Q09_MarksPassFail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks of 3 subjects (out of 100): ");
        double m1 = sc.nextDouble();
        double m2 = sc.nextDouble();
        double m3 = sc.nextDouble();

        double total = m1 + m2 + m3;
        double percentage = total / 3.0;

        System.out.println("Total Marks: " + total);
        System.out.printf("Percentage: %.2f%%%n", percentage);

        if (m1 >= 40 && m2 >= 40 && m3 >= 40) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter marks of 3 subjects (out of 100): 78 65 82
Total Marks: 225.0
Percentage: 75.00%
Result: PASS
```

---

## Q10. Write a program to find the greatest of two numbers using if-else.

**Source Code (`Q10_GreatestOfTwo.java`):**
```java
import java.util.Scanner;

public class Q10_GreatestOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a > b) {
            System.out.println(a + " is greater.");
        } else if (b > a) {
            System.out.println(b + " is greater.");
        } else {
            System.out.println("Both numbers are equal.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter two numbers: 42 67
67 is greater.
```

---

## Q11. Input three numbers and print the largest using nested if-else.

**Source Code (`Q11_LargestOfThreeNested.java`):**
```java
import java.util.Scanner;

public class Q11_LargestOfThreeNested {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int largest;
        if (a >= b) {
            if (a >= c) {
                largest = a;
            } else {
                largest = c;
            }
        } else {
            if (b >= c) {
                largest = b;
            } else {
                largest = c;
            }
        }
        System.out.println("Largest number: " + largest);
        sc.close();
    }
}
```

**Output:**
```text
Enter three numbers: 18 54 39
Largest number: 54
```

---

## Q12. Accept a year and check whether it is a leap year using if-else.

**Source Code (`Q12_LeapYear.java`):**
```java
import java.util.Scanner;

public class Q12_LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is NOT a Leap Year.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter a year: 2024
2024 is a Leap Year.
```

---

## Q13. Accept a number and check whether it is positive, negative, or zero using if-else.

**Source Code (`Q13_PositiveNegativeZero.java`):**
```java
import java.util.Scanner;

public class Q13_PositiveNegativeZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("Positive");
        } else if (num < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter a number: -12
Negative
```

---

## Q14. Accept a character and check if it is a digit, uppercase letter, lowercase letter, or a special character using character classification and if-else.

**Source Code (`Q14_CharacterClassification.java`):**
```java
import java.util.Scanner;

public class Q14_CharacterClassification {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        if (Character.isDigit(ch)) {
            System.out.println(ch + " is a Digit.");
        } else if (Character.isUpperCase(ch)) {
            System.out.println(ch + " is an Uppercase Letter.");
        } else if (Character.isLowerCase(ch)) {
            System.out.println(ch + " is a Lowercase Letter.");
        } else {
            System.out.println(ch + " is a Special Character.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter a character: @
@ is a Special Character.
```

---

## Q15. Accept a 3-digit number and check whether it is an Armstrong number using arithmetic operators and if-else.

**Source Code (`Q15_Armstrong3Digit.java`):**
```java
import java.util.Scanner;

public class Q15_Armstrong3Digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 3-digit number: ");
        int num = sc.nextInt();

        int d1 = num / 100;
        int d2 = (num / 10) % 10;
        int d3 = num % 10;

        int sum = (d1 * d1 * d1) + (d2 * d2 * d2) + (d3 * d3 * d3);
        if (sum == num) {
            System.out.println(num + " is an Armstrong number.");
        } else {
            System.out.println(num + " is NOT an Armstrong number.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter a 3-digit number: 153
153 is an Armstrong number.
```

---

## Q16. Input salary and calculate tax based on income slabs using if-else.

**Source Code (`Q16_IncomeTaxSlab.java`):**
```java
import java.util.Scanner;

public class Q16_IncomeTaxSlab {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter annual income: ");
        double income = sc.nextDouble();
        double tax = 0;

        if (income <= 250000) {
            tax = 0;
        } else if (income <= 500000) {
            tax = (income - 250000) * 0.05;
        } else if (income <= 1000000) {
            tax = (250000 * 0.05) + (income - 500000) * 0.20;
        } else {
            tax = (250000 * 0.05) + (500000 * 0.20) + (income - 1000000) * 0.30;
        }

        System.out.println("Calculated Income Tax: Rs. " + tax);
        sc.close();
    }
}
```

**Output:**
```text
Enter annual income: 650000
Calculated Income Tax: Rs. 42500.0
```

---

## Q17. Accept an integer and check whether it is a palindrome using arithmetic operations and type casting.

**Source Code (`Q17_PalindromeNumber.java`):**
```java
import java.util.Scanner;

public class Q17_PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 3-digit integer: ");
        int num = sc.nextInt();

        int first = num / 100;
        int last = num % 10;

        if (first == last) {
            System.out.println(num + " is a Palindrome.");
        } else {
            System.out.println(num + " is NOT a Palindrome.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter a 3-digit integer: 121
121 is a Palindrome.
```

---

## Q18. Accept a number and print whether it is prime or not using if-else.

**Source Code (`Q18_PrimeCheck.java`):**
```java
import java.util.Scanner;

public class Q18_PrimeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num <= 1) {
            System.out.println(num + " is NOT a prime number.");
        } else {
            boolean isPrime = true;
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println(num + " is a Prime number.");
            } else {
                System.out.println(num + " is NOT a Prime number.");
            }
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter a number: 29
29 is a Prime number.
```

---

## Q19. Accept a character and use if-else to identify whether it's a valid operator (+, -, *, /) and perform the corresponding operation on two input numbers.

**Source Code (`Q19_OperatorValidationCalc.java`):**
```java
import java.util.Scanner;

public class Q19_OperatorValidationCalc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);

        if (op == '+') {
            System.out.println("Result: " + (a + b));
        } else if (op == '-') {
            System.out.println("Result: " + (a - b));
        } else if (op == '*') {
            System.out.println("Result: " + (a * b));
        } else if (op == '/') {
            if (b != 0) System.out.println("Result: " + (a / b));
            else System.out.println("Cannot divide by zero.");
        } else {
            System.out.println("Invalid operator!");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter two numbers: 12 4
Enter operator (+, -, *, /): *
Result: 48.0
```

---

## Q20. Accept age and gender and determine eligibility for marriage (male >= 21, female >= 18) using nested if-else conditions.

**Source Code (`Q20_MarriageEligibility.java`):**
```java
import java.util.Scanner;

public class Q20_MarriageEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter gender (M/F): ");
        char gender = Character.toUpperCase(sc.next().charAt(0));
        System.out.print("Enter age: ");
        int age = sc.nextInt();

        if (gender == 'M') {
            if (age >= 21) {
                System.out.println("Eligible for marriage.");
            } else {
                System.out.println("Not eligible for marriage.");
            }
        } else if (gender == 'F') {
            if (age >= 18) {
                System.out.println("Eligible for marriage.");
            } else {
                System.out.println("Not eligible for marriage.");
            }
        } else {
            System.out.println("Invalid gender input.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter gender (M/F): F
Enter age: 20
Eligible for marriage.
```

---

## Q21. Accept three angles and check whether they can form a valid triangle (sum of angles = 180).

**Source Code (`Q21_ValidTriangleAngles.java`):**
```java
import java.util.Scanner;

public class Q21_ValidTriangleAngles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three angles: ");
        int a1 = sc.nextInt();
        int a2 = sc.nextInt();
        int a3 = sc.nextInt();

        if (a1 > 0 && a2 > 0 && a3 > 0 && (a1 + a2 + a3 == 180)) {
            System.out.println("Valid Triangle.");
        } else {
            System.out.println("Invalid Triangle.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter three angles: 60 70 50
Valid Triangle.
```

---

## Q22. Input the length and breadth of a rectangle, and determine whether it is a square using if-else.

**Source Code (`Q22_RectangleOrSquare.java`):**
```java
import java.util.Scanner;

public class Q22_RectangleOrSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length and breadth: ");
        double l = sc.nextDouble();
        double b = sc.nextDouble();

        if (l == b) {
            System.out.println("It is a Square.");
        } else {
            System.out.println("It is a Rectangle (not a square).");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter length and breadth: 10 10
It is a Square.
```

---

## Q23. Input a temperature in Celsius and convert it to Fahrenheit using type casting and expressions.

**Source Code (`Q23_CelsiusToFahrenheit.java`):**
```java
import java.util.Scanner;

public class Q23_CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        System.out.println("Temperature in Fahrenheit: " + fahrenheit);
        sc.close();
    }
}
```

**Output:**
```text
Enter temperature in Celsius: 37
Temperature in Fahrenheit: 98.6
```

---

## Q24. Accept a number and check whether it is a perfect number (sum of divisors = number) using basic arithmetic and if-else.

**Source Code (`Q24_PerfectNumber.java`):**
```java
import java.util.Scanner;

public class Q24_PerfectNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int sum = 0;

        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }

        if (sum == num && num > 0) {
            System.out.println(num + " is a Perfect Number.");
        } else {
            System.out.println(num + " is NOT a Perfect Number.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter a number: 28
28 is a Perfect Number.
```

---

## Q25. Accept two integers and a logical operator as a character. Use if-else to perform the logical operation and display the result.

**Source Code (`Q25_LogicalOperatorDemo.java`):**
```java
import java.util.Scanner;

public class Q25_LogicalOperatorDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two integers (0 for false, non-zero for true): ");
        boolean b1 = sc.nextInt() != 0;
        boolean b2 = sc.nextInt() != 0;
        System.out.print("Enter logical operator (& for AND, | for OR, ^ for XOR): ");
        char op = sc.next().charAt(0);

        if (op == '&') {
            System.out.println("Result (AND): " + (b1 && b2));
        } else if (op == '|') {
            System.out.println("Result (OR): " + (b1 || b2));
        } else if (op == '^') {
            System.out.println("Result (XOR): " + (b1 ^ b2));
        } else {
            System.out.println("Invalid operator.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter two integers (0 for false, non-zero for true): 1 0
Enter logical operator (& for AND, | for OR, ^ for XOR): |
Result (OR): true
```

---

## Q26. Input a five-digit number and check whether the first and last digits are the same using arithmetic expressions.

**Source Code (`Q26_FiveDigitFirstLastSame.java`):**
```java
import java.util.Scanner;

public class Q26_FiveDigitFirstLastSame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 5-digit number: ");
        int num = sc.nextInt();

        int firstDigit = num / 10000;
        int lastDigit = num % 10;

        if (firstDigit == lastDigit) {
            System.out.println("First and last digits are the SAME (" + firstDigit + ").");
        } else {
            System.out.println("First (" + firstDigit + ") and last (" + lastDigit + ") digits are DIFFERENT.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter a 5-digit number: 54325
First and last digits are the SAME (5).
```

---

## Q27. Input the cost price and selling price of an item. Determine profit or loss, and by how much, using if-else.

**Source Code (`Q27_ProfitOrLoss.java`):**
```java
import java.util.Scanner;

public class Q27_ProfitOrLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Cost Price and Selling Price: ");
        double cp = sc.nextDouble();
        double sp = sc.nextDouble();

        if (sp > cp) {
            System.out.println("Profit of Rs. " + (sp - cp));
        } else if (cp > sp) {
            System.out.println("Loss of Rs. " + (cp - sp));
        } else {
            System.out.println("No Profit, No Loss.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter Cost Price and Selling Price: 500 620
Profit of Rs. 120.0
```

---

## Q28. Accept a number and display the number of digits using expressions and if-else.

**Source Code (`Q28_CountDigitsIfElse.java`):**
```java
import java.util.Scanner;

public class Q28_CountDigitsIfElse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer (up to 5 digits): ");
        int num = Math.abs(sc.nextInt());

        if (num < 10) {
            System.out.println("1 digit");
        } else if (num < 100) {
            System.out.println("2 digits");
        } else if (num < 1000) {
            System.out.println("3 digits");
        } else if (num < 10000) {
            System.out.println("4 digits");
        } else if (num < 100000) {
            System.out.println("5 digits");
        } else {
            System.out.println("More than 5 digits");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter a positive integer (up to 5 digits): 4589
4 digits
```

---

## Q29. Input the height (in cm) of a person and classify them as short (<150), average (150-170), or tall (>170).

**Source Code (`Q29_HeightClassification.java`):**
```java
import java.util.Scanner;

public class Q29_HeightClassification {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter height in cm: ");
        double height = sc.nextDouble();

        if (height < 150) {
            System.out.println("Category: Short");
        } else if (height <= 170) {
            System.out.println("Category: Average");
        } else {
            System.out.println("Category: Tall");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter height in cm: 164
Category: Average
```

---

## Q30. Write a Java program to simulate a simple calculator that takes two numbers and an operator (+, -, *, /) and performs the corresponding operation using if-else.

**Source Code (`Q30_SimpleCalculatorIfElse.java`):**
```java
import java.util.Scanner;

public class Q30_SimpleCalculatorIfElse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);
        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        if (op == '+') {
            System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
        } else if (op == '-') {
            System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
        } else if (op == '*') {
            System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));
        } else if (op == '/') {
            if (num2 != 0) System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
            else System.out.println("Error: Division by zero.");
        } else {
            System.out.println("Invalid operator.");
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter first number: 25
Enter operator (+, -, *, /): -
Enter second number: 9
25.0 - 9.0 = 16.0
```

---

