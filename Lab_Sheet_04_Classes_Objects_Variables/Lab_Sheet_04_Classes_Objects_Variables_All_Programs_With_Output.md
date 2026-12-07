# Lab Sheet 04 Classes Objects Variables — Source Code & Output

## Q1. Create a class Student with instance fields name, age and a class variable count to track number of students. Use local variables to assign values and display details.

**Source Code (`Q01_StudentClass.java`):**
```java
public class Q01_StudentClass {
    String name;
    int age;
    static int count = 0;

    void setAndDisplay(String n, int a) {
        String localName = n;
        int localAge = a;
        this.name = localName;
        this.age = localAge;
        count++;
        System.out.println("Student Name: " + name + ", Age: " + age + ", Total Students: " + count);
    }

    public static void main(String[] args) {
        Q01_StudentClass s1 = new Q01_StudentClass();
        s1.setAndDisplay("Avantika", 20);
        Q01_StudentClass s2 = new Q01_StudentClass();
        s2.setAndDisplay("Saanvi", 19);
    }
}
```

**Output:**
```text
Student Name: Avantika, Age: 20, Total Students: 1
Student Name: Saanvi, Age: 19, Total Students: 2
```

---

## Q2. Create a class Rectangle with instance fields length, breadth, a class variable shapeName = "Rectangle". Write methods with local variables to calculate and display the area.

**Source Code (`Q02_RectangleClass.java`):**
```java
public class Q02_RectangleClass {
    double length, breadth;
    static String shapeName = "Rectangle";

    void calculateArea(double l, double b) {
        this.length = l;
        this.breadth = b;
        double area = length * breadth;
        System.out.println("Shape: " + shapeName + " | Area: " + area);
    }

    public static void main(String[] args) {
        Q02_RectangleClass r = new Q02_RectangleClass();
        r.calculateArea(12.5, 4.0);
    }
}
```

**Output:**
```text
Shape: Rectangle | Area: 50.0
```

---

## Q3. Create a class Circle with instance field radius, a class variable PI = 3.14. Use local variables to calculate area and circumference.

**Source Code (`Q03_CircleClass.java`):**
```java
public class Q03_CircleClass {
    double radius;
    static double PI = 3.14;

    void compute(double r) {
        this.radius = r;
        double area = PI * radius * radius;
        double circumference = 2 * PI * radius;
        System.out.println("Radius: " + radius + " | Area: " + area + " | Circumference: " + circumference);
    }

    public static void main(String[] args) {
        Q03_CircleClass c = new Q03_CircleClass();
        c.compute(5.0);
    }
}
```

**Output:**
```text
Radius: 5.0 | Area: 78.5 | Circumference: 31.400000000000002
```

---

## Q4. Create a class Employee with instance fields empId, salary, and a class variable companyName. Display employee details using local variables.

**Source Code (`Q04_EmployeeClass.java`):**
```java
public class Q04_EmployeeClass {
    int empId;
    double salary;
    static String companyName = "TechCorp India";

    void display(int id, double sal) {
        int localId = id;
        double localSal = sal;
        this.empId = localId;
        this.salary = localSal;
        System.out.println("Company: " + companyName + " | ID: " + empId + " | Salary: " + salary);
    }

    public static void main(String[] args) {
        Q04_EmployeeClass e = new Q04_EmployeeClass();
        e.display(101, 65000.0);
    }
}
```

**Output:**
```text
Company: TechCorp India | ID: 101 | Salary: 65000.0
```

---

## Q5. Create a class Book with fields title, author, price, and a class variable publisher. Use local variables to set and display book details.

**Source Code (`Q05_BookClass.java`):**
```java
public class Q05_BookClass {
    String title, author;
    double price;
    static String publisher = "Oxford Press";

    void setAndShow(String t, String a, double p) {
        String lt = t, la = a;
        double lp = p;
        title = lt; author = la; price = lp;
        System.out.println("Book: " + title + " by " + author + " | Price: Rs." + price + " | Publisher: " + publisher);
    }

    public static void main(String[] args) {
        Q05_BookClass b = new Q05_BookClass();
        b.setAndShow("Effective Java", "Joshua Bloch", 750.0);
    }
}
```

**Output:**
```text
Book: Effective Java by Joshua Bloch | Price: Rs.750.0 | Publisher: Oxford Press
```

---

## Q6. Create a class Car with fields brand, mileage, and a class variable wheels = 4. Display details using local variables.

**Source Code (`Q06_CarClass.java`):**
```java
public class Q06_CarClass {
    String brand;
    double mileage;
    static int wheels = 4;

    void show(String b, double m) {
        String lb = b;
        double lm = m;
        brand = lb; mileage = lm;
        System.out.println("Car: " + brand + " | Mileage: " + mileage + " km/l | Wheels: " + wheels);
    }

    public static void main(String[] args) {
        Q06_CarClass c = new Q06_CarClass();
        c.show("Hyundai Creta", 18.5);
    }
}
```

**Output:**
```text
Car: Hyundai Creta | Mileage: 18.5 km/l | Wheels: 4
```

---

## Q7. Create a class BankAccount with fields accountNumber, balance, and a class variable bankName. Use local variables in deposit method.

**Source Code (`Q07_BankAccountDeposit.java`):**
```java
public class Q07_BankAccountDeposit {
    String accountNumber;
    double balance;
    static String bankName = "State Bank of India";

    void deposit(double amount) {
        double updatedBalance = balance + amount;
        balance = updatedBalance;
        System.out.println(bankName + " | Acc: " + accountNumber + " | Deposited: " + amount + " | New Balance: " + balance);
    }

    public static void main(String[] args) {
        Q07_BankAccountDeposit acc = new Q07_BankAccountDeposit();
        acc.accountNumber = "SBIN001234";
        acc.balance = 5000.0;
        acc.deposit(2500.0);
    }
}
```

**Output:**
```text
State Bank of India | Acc: SBIN001234 | Deposited: 2500.0 | New Balance: 7500.0
```

---

## Q8. Create a class Pen with fields color, type, and a class variable manufacturer. Use local variables to display pen details.

**Source Code (`Q08_PenClass.java`):**
```java
public class Q08_PenClass {
    String color, type;
    static String manufacturer = "Reynolds";

    void display(String c, String t) {
        String lc = c, lt = t;
        color = lc; type = lt;
        System.out.println("Manufacturer: " + manufacturer + " | Color: " + color + " | Type: " + type);
    }

    public static void main(String[] args) {
        Q08_PenClass p = new Q08_PenClass();
        p.display("Blue", "Gel");
    }
}
```

**Output:**
```text
Manufacturer: Reynolds | Color: Blue | Type: Gel
```

---

## Q9. Create a class Laptop with fields brand, RAM, and a class variable os = "Windows". Use local variables to display details.

**Source Code (`Q09_LaptopClass.java`):**
```java
public class Q09_LaptopClass {
    String brand;
    int RAM;
    static String os = "Windows";

    void display(String b, int r) {
        String lb = b;
        int lr = r;
        brand = lb; RAM = lr;
        System.out.println("Laptop: " + brand + " | RAM: " + RAM + "GB | OS: " + os);
    }

    public static void main(String[] args) {
        Q09_LaptopClass l = new Q09_LaptopClass();
        l.display("HP Pavilion", 16);
    }
}
```

**Output:**
```text
Laptop: HP Pavilion | RAM: 16GB | OS: Windows
```

---

## Q10. Create a class Movie with fields name, genre, rating, and a class variable industry. Display movie details using local variables.

**Source Code (`Q10_MovieClass.java`):**
```java
public class Q10_MovieClass {
    String name, genre;
    double rating;
    static String industry = "Bollywood";

    void show(String n, String g, double r) {
        String ln = n, lg = g;
        double lr = r;
        name = ln; genre = lg; rating = lr;
        System.out.println("Industry: " + industry + " | Movie: " + name + " | Genre: " + genre + " | Rating: " + rating);
    }

    public static void main(String[] args) {
        Q10_MovieClass m = new Q10_MovieClass();
        m.show("3 Idiots", "Comedy/Drama", 8.4);
    }
}
```

**Output:**
```text
Industry: Bollywood | Movie: 3 Idiots | Genre: Comedy/Drama | Rating: 8.4
```

---

## Q11. Create a class Calculator with methods for add, subtract, multiply, divide using local variables. Add a class variable operationsCount to count total operations done.

**Source Code (`Q11_CalculatorOpsCount.java`):**
```java
public class Q11_CalculatorOpsCount {
    static int operationsCount = 0;

    double add(double a, double b) { operationsCount++; double res = a + b; return res; }
    double subtract(double a, double b) { operationsCount++; double res = a - b; return res; }
    double multiply(double a, double b) { operationsCount++; double res = a * b; return res; }
    double divide(double a, double b) { operationsCount++; double res = b != 0 ? a / b : 0; return res; }

    public static void main(String[] args) {
        Q11_CalculatorOpsCount calc = new Q11_CalculatorOpsCount();
        System.out.println("Add: " + calc.add(10, 5));
        System.out.println("Multiply: " + calc.multiply(4, 3));
        System.out.println("Total Operations: " + operationsCount);
    }
}
```

**Output:**
```text
Add: 15.0
Multiply: 12.0
Total Operations: 2
```

---

## Q12. Create a class StudentMarks with fields marks1, marks2, marks3, and a class variable universityName. Use local variables to calculate average.

**Source Code (`Q12_StudentMarksAvg.java`):**
```java
public class Q12_StudentMarksAvg {
    double marks1, marks2, marks3;
    static String universityName = "COER University";

    void calculateAverage(double m1, double m2, double m3) {
        marks1 = m1; marks2 = m2; marks3 = m3;
        double avg = (marks1 + marks2 + marks3) / 3.0;
        System.out.printf("%s | Average Marks: %.2f%n", universityName, avg);
    }

    public static void main(String[] args) {
        Q12_StudentMarksAvg sm = new Q12_StudentMarksAvg();
        sm.calculateAverage(84, 90, 88);
    }
}
```

**Output:**
```text
COER University | Average Marks: 87.33
```

---

## Q13. Create a class Temperature with a field celsius and a class variable scale = "Celsius". Use local variables to convert into Fahrenheit and Kelvin.

**Source Code (`Q13_TemperatureConversion.java`):**
```java
public class Q13_TemperatureConversion {
    double celsius;
    static String scale = "Celsius";

    void convert(double c) {
        this.celsius = c;
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;
        double kelvin = celsius + 273.15;
        System.out.println(celsius + " " + scale + " = " + fahrenheit + " F | " + kelvin + " K");
    }

    public static void main(String[] args) {
        Q13_TemperatureConversion t = new Q13_TemperatureConversion();
        t.convert(25.0);
    }
}
```

**Output:**
```text
25.0 Celsius = 77.0 F | 298.15 K
```

---

## Q14. Create a class Person with fields name, age and a class variable country. Use local variables to check voting eligibility.

**Source Code (`Q14_PersonVotingEligibility.java`):**
```java
public class Q14_PersonVotingEligibility {
    String name;
    int age;
    static String country = "India";

    void checkEligibility(String n, int a) {
        name = n; age = a;
        boolean eligible = (age >= 18);
        System.out.println(name + " (" + country + ") - Eligible to vote: " + eligible);
    }

    public static void main(String[] args) {
        Q14_PersonVotingEligibility p = new Q14_PersonVotingEligibility();
        p.checkEligibility("Avantika", 20);
    }
}
```

**Output:**
```text
Avantika (India) - Eligible to vote: true
```

---

## Q15. Create a class SimpleInterest with fields principal, rate, time, and a class variable bank. Use local variables to calculate interest.

**Source Code (`Q15_SimpleInterestClass.java`):**
```java
public class Q15_SimpleInterestClass {
    double principal, rate, time;
    static String bank = "HDFC Bank";

    void compute(double p, double r, double t) {
        principal = p; rate = r; time = t;
        double si = (principal * rate * time) / 100.0;
        System.out.println(bank + " | Simple Interest: Rs. " + si);
    }

    public static void main(String[] args) {
        Q15_SimpleInterestClass s = new Q15_SimpleInterestClass();
        s.compute(20000, 6.5, 3);
    }
}
```

**Output:**
```text
HDFC Bank | Simple Interest: Rs. 3900.0
```

---

## Q16. Create a class Triangle with sides a, b, c, and a class variable type = "Scalene/Isosceles/Equilateral". Use local variables to check validity.

**Source Code (`Q16_TriangleValidity.java`):**
```java
public class Q16_TriangleValidity {
    double a, b, c;
    static String type = "Scalene/Isosceles/Equilateral";

    void checkValidity(double s1, double s2, double s3) {
        a = s1; b = s2; c = s3;
        boolean valid = (a + b > c) && (b + c > a) && (a + c > b);
        System.out.println("Possible Types: " + type + " | Triangle Valid: " + valid);
    }

    public static void main(String[] args) {
        Q16_TriangleValidity t = new Q16_TriangleValidity();
        t.checkValidity(5, 5, 8);
    }
}
```

**Output:**
```text
Possible Types: Scalene/Isosceles/Equilateral | Triangle Valid: true
```

---

## Q17. Create a class StudentGrade with fields name, marks, and a class variable passingMarks. Use local variables to assign grade.

**Source Code (`Q17_StudentGradeClass.java`):**
```java
public class Q17_StudentGradeClass {
    String name;
    int marks;
    static int passingMarks = 40;

    void assignGrade(String n, int m) {
        name = n; marks = m;
        char grade;
        if (marks >= 90) grade = 'A';
        else if (marks >= 75) grade = 'B';
        else if (marks >= passingMarks) grade = 'C';
        else grade = 'F';
        System.out.println("Student: " + name + " | Marks: " + marks + " | Grade: " + grade);
    }

    public static void main(String[] args) {
        Q17_StudentGradeClass sg = new Q17_StudentGradeClass();
        sg.assignGrade("Riya", 82);
    }
}
```

**Output:**
```text
Student: Riya | Marks: 82 | Grade: B
```

---

## Q18. Create a class ElectricBill with a field units and a class variable fixedCharge. Use local variables to calculate total bill.

**Source Code (`Q18_ElectricBillClass.java`):**
```java
public class Q18_ElectricBillClass {
    int units;
    static double fixedCharge = 150.0;

    void calculateBill(int u) {
        this.units = u;
        double ratePerUnit = 6.5;
        double totalBill = fixedCharge + (units * ratePerUnit);
        System.out.println("Units: " + units + " | Total Electric Bill: Rs. " + totalBill);
    }

    public static void main(String[] args) {
        Q18_ElectricBillClass eb = new Q18_ElectricBillClass();
        eb.calculateBill(200);
    }
}
```

**Output:**
```text
Units: 200 | Total Electric Bill: Rs. 1450.0
```

---

## Q19. Create a class Product with fields id, name, price, and a class variable discountRate. Use local variables to calculate final price.

**Source Code (`Q19_ProductDiscountClass.java`):**
```java
public class Q19_ProductDiscountClass {
    int id;
    String name;
    double price;
    static double discountRate = 10.0; // 10%

    void displayFinalPrice(int pid, String pname, double pprice) {
        id = pid; name = pname; price = pprice;
        double discountAmt = price * (discountRate / 100.0);
        double finalPrice = price - discountAmt;
        System.out.println("Product: " + name + " | Original: " + price + " | Final Price: " + finalPrice);
    }

    public static void main(String[] args) {
        Q19_ProductDiscountClass p = new Q19_ProductDiscountClass();
        p.displayFinalPrice(1, "Wireless Mouse", 1200.0);
    }
}
```

**Output:**
```text
Product: Wireless Mouse | Original: 1200.0 | Final Price: 1080.0
```

---

## Q20. Create a class BankAccount with fields balance, and a class variable bankCode. Use local variables to ensure withdrawal does not exceed balance.

**Source Code (`Q20_BankWithdrawValidation.java`):**
```java
public class Q20_BankWithdrawValidation {
    double balance;
    static String bankCode = "ICIC0001";

    void withdraw(double amount) {
        double currentBal = balance;
        if (amount <= currentBal && amount > 0) {
            balance = currentBal - amount;
            System.out.println("[" + bankCode + "] Withdrawn: " + amount + " | Remaining: " + balance);
        } else {
            System.out.println("[" + bankCode + "] Insufficient balance or invalid amount.");
        }
    }

    public static void main(String[] args) {
        Q20_BankWithdrawValidation acc = new Q20_BankWithdrawValidation();
        acc.balance = 3000.0;
        acc.withdraw(1200.0);
        acc.withdraw(2500.0);
    }
}
```

**Output:**
```text
[ICIC0001] Withdrawn: 1200.0 | Remaining: 1800.0
[ICIC0001] Insufficient balance or invalid amount.
```

---

## Q21. Create a class Palindrome with a method using local variables to check if a number is palindrome. Add a class variable countChecks.

**Source Code (`Q21_PalindromeCounter.java`):**
```java
public class Q21_PalindromeCounter {
    static int countChecks = 0;

    boolean isPalindrome(int num) {
        countChecks++;
        int temp = num, rev = 0;
        while (temp > 0) {
            rev = rev * 10 + (temp % 10);
            temp /= 10;
        }
        return rev == num;
    }

    public static void main(String[] args) {
        Q21_PalindromeCounter p = new Q21_PalindromeCounter();
        System.out.println("121 is Palindrome: " + p.isPalindrome(121));
        System.out.println("123 is Palindrome: " + p.isPalindrome(123));
        System.out.println("Total Checks: " + countChecks);
    }
}
```

**Output:**
```text
121 is Palindrome: true
123 is Palindrome: false
Total Checks: 2
```

---

## Q22. Create a class Armstrong with a method using local variables to check Armstrong number. Add a class variable totalChecks.

**Source Code (`Q22_ArmstrongCounter.java`):**
```java
public class Q22_ArmstrongCounter {
    static int totalChecks = 0;

    boolean isArmstrong(int num) {
        totalChecks++;
        int temp = num, sum = 0;
        int digits = String.valueOf(num).length();
        while (temp > 0) {
            sum += Math.pow(temp % 10, digits);
            temp /= 10;
        }
        return sum == num;
    }

    public static void main(String[] args) {
        Q22_ArmstrongCounter a = new Q22_ArmstrongCounter();
        System.out.println("153 is Armstrong: " + a.isArmstrong(153));
        System.out.println("Total Checks: " + totalChecks);
    }
}
```

**Output:**
```text
153 is Armstrong: true
Total Checks: 1
```

---

## Q23. Create a class PrimeChecker with a method using local variables to check prime. Add a class variable totalPrimeChecks.

**Source Code (`Q23_PrimeCheckerCounter.java`):**
```java
public class Q23_PrimeCheckerCounter {
    static int totalPrimeChecks = 0;

    boolean isPrime(int n) {
        totalPrimeChecks++;
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Q23_PrimeCheckerCounter pc = new Q23_PrimeCheckerCounter();
        System.out.println("17 is Prime: " + pc.isPrime(17));
        System.out.println("20 is Prime: " + pc.isPrime(20));
        System.out.println("Total Prime Checks: " + totalPrimeChecks);
    }
}
```

**Output:**
```text
17 is Prime: true
20 is Prime: false
Total Prime Checks: 2
```

---

## Q24. Create a class Fibonacci with a method to display first N terms using local variables. Add a class variable seriesCount.

**Source Code (`Q24_FibonacciSeriesCount.java`):**
```java
public class Q24_FibonacciSeriesCount {
    static int seriesCount = 0;

    void printSeries(int n) {
        seriesCount++;
        int a = 0, b = 1;
        System.out.print("Series #" + seriesCount + ": ");
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Q24_FibonacciSeriesCount f = new Q24_FibonacciSeriesCount();
        f.printSeries(7);
        f.printSeries(5);
    }
}
```

**Output:**
```text
Series #1: 0 1 1 2 3 5 8 
Series #2: 0 1 1 2 3 
```

---

## Q25. Create a class Factorial with a method to compute factorial using local variables. Add a class variable totalCalls.

**Source Code (`Q25_FactorialCallsCount.java`):**
```java
public class Q25_FactorialCallsCount {
    static int totalCalls = 0;

    long compute(int n) {
        totalCalls++;
        long fact = 1;
        for (int i = 2; i <= n; i++) fact *= i;
        return fact;
    }

    public static void main(String[] args) {
        Q25_FactorialCallsCount f = new Q25_FactorialCallsCount();
        System.out.println("5! = " + f.compute(5));
        System.out.println("6! = " + f.compute(6));
        System.out.println("Total Calls: " + totalCalls);
    }
}
```

**Output:**
```text
5! = 120
6! = 720
Total Calls: 2
```

---

## Q26. Create a class Matrix with fields for 2x2 matrix and a class variable matrixType. Use local variables to add and subtract two matrices.

**Source Code (`Q26_Matrix2x2Ops.java`):**
```java
public class Q26_Matrix2x2Ops {
    int[][] data = new int[2][2];
    static String matrixType = "2x2 Square Matrix";

    Q26_Matrix2x2Ops(int[][] d) { this.data = d; }

    void addAndSubtract(Q26_Matrix2x2Ops other) {
        int[][] sum = new int[2][2];
        int[][] diff = new int[2][2];
        System.out.println("Type: " + matrixType);
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                sum[i][j] = this.data[i][j] + other.data[i][j];
                diff[i][j] = this.data[i][j] - other.data[i][j];
            }
        }
        System.out.println("Sum: [" + sum[0][0] + "," + sum[0][1] + "; " + sum[1][0] + "," + sum[1][1] + "]");
        System.out.println("Diff: [" + diff[0][0] + "," + diff[0][1] + "; " + diff[1][0] + "," + diff[1][1] + "]");
    }

    public static void main(String[] args) {
        Q26_Matrix2x2Ops m1 = new Q26_Matrix2x2Ops(new int[][]{{5, 6}, {7, 8}});
        Q26_Matrix2x2Ops m2 = new Q26_Matrix2x2Ops(new int[][]{{1, 2}, {3, 4}});
        m1.addAndSubtract(m2);
    }
}
```

**Output:**
```text
Type: 2x2 Square Matrix
Sum: [6,8; 10,12]
Diff: [4,4; 4,4]
```

---

## Q27. Create a class StringReverse with a method using local variables to reverse a string. Add a class variable totalReversals.

**Source Code (`Q27_StringReverseCount.java`):**
```java
public class Q27_StringReverseCount {
    static int totalReversals = 0;

    String reverse(String str) {
        totalReversals++;
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }
        return rev;
    }

    public static void main(String[] args) {
        Q27_StringReverseCount sr = new Q27_StringReverseCount();
        System.out.println("Reversed: " + sr.reverse("JavaLab"));
        System.out.println("Total Reversals: " + totalReversals);
    }
}
```

**Output:**
```text
Reversed: baLavaJ
Total Reversals: 1
```

---

## Q28. Create a class WordCounter with a method using local variables to count words in a sentence. Add a class variable language.

**Source Code (`Q28_WordCounterClass.java`):**
```java
public class Q28_WordCounterClass {
    static String language = "English";

    int countWords(String sentence) {
        String trimmed = sentence.trim();
        if (trimmed.isEmpty()) return 0;
        String[] words = trimmed.split("\s+");
        return words.length;
    }

    public static void main(String[] args) {
        Q28_WordCounterClass wc = new Q28_WordCounterClass();
        String text = "Java programming at COER University";
        System.out.println("Language: " + language + " | Word Count: " + wc.countWords(text));
    }
}
```

**Output:**
```text
Language: English | Word Count: 5
```

---

## Q29. Create a class Employee with fields name, salary, and a class variable organization. Use local variables to compare salaries of two employees.

**Source Code (`Q29_CompareEmployeeSalaries.java`):**
```java
public class Q29_CompareEmployeeSalaries {
    String name;
    double salary;
    static String organization = "GlobalSoft";

    Q29_CompareEmployeeSalaries(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    static void compare(Q29_CompareEmployeeSalaries e1, Q29_CompareEmployeeSalaries e2) {
        double diff = Math.abs(e1.salary - e2.salary);
        String higher = e1.salary > e2.salary ? e1.name : e2.name;
        System.out.println(organization + " | Higher earner: " + higher + " by Rs. " + diff);
    }

    public static void main(String[] args) {
        Q29_CompareEmployeeSalaries emp1 = new Q29_CompareEmployeeSalaries("Aman", 75000);
        Q29_CompareEmployeeSalaries emp2 = new Q29_CompareEmployeeSalaries("Neha", 82000);
        compare(emp1, emp2);
    }
}
```

**Output:**
```text
GlobalSoft | Higher earner: Neha by Rs. 7000.0
```

---

## Q30. Create a class Library with fields booksAvailable, and a class variable libraryName. Use local variables to update issue and return operations.

**Source Code (`Q30_LibraryIssueReturn.java`):**
```java
public class Q30_LibraryIssueReturn {
    int booksAvailable;
    static String libraryName = "COER Central Library";

    Q30_LibraryIssueReturn(int initial) { this.booksAvailable = initial; }

    void issueBooks(int count) {
        int updated = booksAvailable - count;
        if (updated >= 0) {
            booksAvailable = updated;
            System.out.println(libraryName + " | Issued: " + count + " | Available: " + booksAvailable);
        }
    }

    void returnBooks(int count) {
        int updated = booksAvailable + count;
        booksAvailable = updated;
        System.out.println(libraryName + " | Returned: " + count + " | Available: " + booksAvailable);
    }

    public static void main(String[] args) {
        Q30_LibraryIssueReturn lib = new Q30_LibraryIssueReturn(50);
        lib.issueBooks(5);
        lib.returnBooks(2);
    }
}
```

**Output:**
```text
COER Central Library | Issued: 5 | Available: 45
COER Central Library | Returned: 2 | Available: 47
```

---

