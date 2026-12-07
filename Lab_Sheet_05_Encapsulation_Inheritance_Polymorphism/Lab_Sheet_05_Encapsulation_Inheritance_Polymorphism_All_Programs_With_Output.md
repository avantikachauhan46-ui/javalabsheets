# Lab Sheet 05 Encapsulation Inheritance Polymorphism — Source Code & Output

## Q1. Create a class Student with private variables name, rollNo, and marks. Create getters, setters, and displayDetails().

**Source Code (`Q01_StudentEncapsulation.java`):**
```java
public class Q01_StudentEncapsulation {
    private String name;
    private int rollNo;
    private double marks;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getRollNo() { return rollNo; }
    public void setRollNo(int rollNo) { this.rollNo = rollNo; }
    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    public void displayDetails() {
        System.out.println("Name: " + getName() + " | Roll No: " + getRollNo() + " | Marks: " + getMarks());
    }

    public static void main(String[] args) {
        Q01_StudentEncapsulation s = new Q01_StudentEncapsulation();
        s.setName("Avantika Chauhan");
        s.setRollNo(11);
        s.setMarks(92.5);
        s.displayDetails();
    }
}
```

**Output:**
```text
Name: Avantika Chauhan | Roll No: 11 | Marks: 92.5
```

---

## Q2. Create a BankAccount class with private accountNumber, accountHolder, and balance. Add deposit(double) and withdraw(double) with validation.

**Source Code (`Q02_BankAccountEncapsulation.java`):**
```java
public class Q02_BankAccountEncapsulation {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public void setAccountNumber(String acc) { this.accountNumber = acc; }
    public void setAccountHolder(String holder) { this.accountHolder = holder; }
    public void setBalance(double bal) { this.balance = bal; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | Remaining Balance: " + balance);
        } else {
            System.out.println("Invalid withdrawal or insufficient funds.");
        }
    }

    public static void main(String[] args) {
        Q02_BankAccountEncapsulation b = new Q02_BankAccountEncapsulation();
        b.setAccountNumber("ACC1001");
        b.setAccountHolder("Avantika");
        b.setBalance(5000);
        b.deposit(1500);
        b.withdraw(8000);
        b.withdraw(2000);
    }
}
```

**Output:**
```text
Deposited: 1500.0 | New Balance: 6500.0
Invalid withdrawal or insufficient funds.
Withdrawn: 2000.0 | Remaining Balance: 4500.0
```

---

## Q3. Create an Employee class with private employeeId, employeeName, and salary. Validate salary between 0 and 1,000,000 inside setter.

**Source Code (`Q03_EmployeeSalaryValidation.java`):**
```java
public class Q03_EmployeeSalaryValidation {
    private int employeeId;
    private String employeeName;
    private double salary;

    public void setEmployeeId(int id) { this.employeeId = id; }
    public void setEmployeeName(String name) { this.employeeName = name; }

    public void setSalary(double salary) {
        if (salary < 0 || salary > 1000000) {
            System.out.println("Invalid salary (" + salary + "). Must be between 0 and 1,000,000.");
        } else {
            this.salary = salary;
        }
    }

    public void display() {
        System.out.println("ID: " + employeeId + " | Name: " + employeeName + " | Salary: " + salary);
    }

    public static void main(String[] args) {
        Q03_EmployeeSalaryValidation emp = new Q03_EmployeeSalaryValidation();
        emp.setEmployeeId(201);
        emp.setEmployeeName("Rohan");
        emp.setSalary(55000);
        emp.display();
        emp.setSalary(1500000); // Invalid test
    }
}
```

**Output:**
```text
ID: 201 | Name: Rohan | Salary: 55000.0
Invalid salary (1500000.0). Must be between 0 and 1,000,000.
```

---

## Q4. Create parent class Animal with eat() and sleep(), and child class Dog extends Animal with bark().

**Source Code (`Q04_SingleInheritanceAnimalDog.java`):**
```java
class Animal4 {
    void eat() { System.out.println("Animal is eating."); }
    void sleep() { System.out.println("Animal is sleeping."); }
}

class Dog4 extends Animal4 {
    void bark() { System.out.println("Dog is barking."); }
}

public class Q04_SingleInheritanceAnimalDog {
    public static void main(String[] args) {
        Dog4 d = new Dog4();
        d.eat();
        d.sleep();
        d.bark();
    }
}
```

**Output:**
```text
Animal is eating.
Animal is sleeping.
Dog is barking.
```

---

## Q5. Create Person with name, age, displayPerson(), and Student extends Person with rollNo, course, displayStudent().

**Source Code (`Q05_SingleInheritancePersonStudent.java`):**
```java
class Person5 {
    String name;
    int age;
    void displayPerson() { System.out.println("Name: " + name + ", Age: " + age); }
}

class Student5 extends Person5 {
    int rollNo;
    String course;
    void displayStudent() {
        displayPerson();
        System.out.println("Roll No: " + rollNo + ", Course: " + course);
    }
}

public class Q05_SingleInheritancePersonStudent {
    public static void main(String[] args) {
        Student5 s = new Student5();
        s.name = "Avantika";
        s.age = 20;
        s.rollNo = 11;
        s.course = "BCA AI & ML";
        s.displayStudent();
    }
}
```

**Output:**
```text
Name: Avantika, Age: 20
Roll No: 11, Course: BCA AI & ML
```

---

## Q6. Create encapsulated Employee class with private name and salary, and Manager extends Employee with department and displayManager().

**Source Code (`Q06_EncapsulationInheritanceManager.java`):**
```java
class Employee6 {
    private String name;
    private double salary;
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}

class Manager6 extends Employee6 {
    String department;
    void displayManager() {
        System.out.println("Manager: " + getName() + " | Salary: " + getSalary() + " | Dept: " + department);
    }
}

public class Q06_EncapsulationInheritanceManager {
    public static void main(String[] args) {
        Manager6 m = new Manager6();
        m.setName("Vikram");
        m.setSalary(95000);
        m.department = "Engineering";
        m.displayManager();
    }
}
```

**Output:**
```text
Manager: Vikram | Salary: 95000.0 | Dept: Engineering
```

---

## Q7. Create three classes: Animal -> eat(), Dog extends Animal -> bark(), Puppy extends Dog -> play().

**Source Code (`Q07_MultilevelAnimalDogPuppy.java`):**
```java
class Animal7 { void eat() { System.out.println("Eating..."); } }
class Dog7 extends Animal7 { void bark() { System.out.println("Barking..."); } }
class Puppy7 extends Dog7 { void play() { System.out.println("Playing..."); } }

public class Q07_MultilevelAnimalDogPuppy {
    public static void main(String[] args) {
        Puppy7 p = new Puppy7();
        p.eat();
        p.bark();
        p.play();
    }
}
```

**Output:**
```text
Eating...
Barking...
Playing...
```

---

## Q8. Create Person -> name, Employee extends Person -> employeeId, Manager extends Employee -> department.

**Source Code (`Q08_MultilevelPersonEmployeeManager.java`):**
```java
class Person8 {
    String name = "Aniket";
    void displayName() { System.out.println("Name: " + name); }
}
class Employee8 extends Person8 {
    int employeeId = 504;
    void displayEmployee() { System.out.println("Employee ID: " + employeeId); }
}
class Manager8 extends Employee8 {
    String department = "IT Operations";
    void displayManager() {
        displayName();
        displayEmployee();
        System.out.println("Department: " + department);
    }
}

public class Q08_MultilevelPersonEmployeeManager {
    public static void main(String[] args) {
        Manager8 m = new Manager8();
        m.displayManager();
    }
}
```

**Output:**
```text
Name: Aniket
Employee ID: 504
Department: IT Operations
```

---

## Q9. Create Vehicle -> start(), stop(), Car extends Vehicle -> drive(), ElectricCar extends Car -> chargeBattery().

**Source Code (`Q09_MultilevelVehicleCarElectricCar.java`):**
```java
class Vehicle9 {
    void start() { System.out.println("Vehicle started."); }
    void stop() { System.out.println("Vehicle stopped."); }
}
class Car9 extends Vehicle9 {
    void drive() { System.out.println("Car is driving."); }
}
class ElectricCar9 extends Car9 {
    void chargeBattery() { System.out.println("Battery charging..."); }
}

public class Q09_MultilevelVehicleCarElectricCar {
    public static void main(String[] args) {
        ElectricCar9 ec = new ElectricCar9();
        ec.start();
        ec.drive();
        ec.chargeBattery();
        ec.stop();
    }
}
```

**Output:**
```text
Vehicle started.
Car is driving.
Battery charging...
Vehicle stopped.
```

---

## Q10. Create Animal -> eat(), Dog extends Animal -> bark(), Cat extends Animal -> meow().

**Source Code (`Q10_HierarchicalAnimalDogCat.java`):**
```java
class Animal10 { void eat() { System.out.println("Animal eats food."); } }
class Dog10 extends Animal10 { void bark() { System.out.println("Dog barks."); } }
class Cat10 extends Animal10 { void meow() { System.out.println("Cat meows."); } }

public class Q10_HierarchicalAnimalDogCat {
    public static void main(String[] args) {
        Dog10 d = new Dog10();
        d.eat(); d.bark();
        Cat10 c = new Cat10();
        c.eat(); c.meow();
    }
}
```

**Output:**
```text
Animal eats food.
Dog barks.
Animal eats food.
Cat meows.
```

---

## Q11. Create Person with name and displayName(), Student extends Person with course and study(), Teacher extends Person with subject and teach().

**Source Code (`Q11_HierarchicalPersonStudentTeacher.java`):**
```java
class Person11 {
    String name;
    void displayName() { System.out.println("Name: " + name); }
}
class Student11 extends Person11 {
    String course = "BCA";
    void study() { displayName(); System.out.println("Studying: " + course); }
}
class Teacher11 extends Person11 {
    String subject = "Java Programming";
    void teach() { displayName(); System.out.println("Teaching: " + subject); }
}

public class Q11_HierarchicalPersonStudentTeacher {
    public static void main(String[] args) {
        Student11 s = new Student11(); s.name = "Avantika"; s.study();
        Teacher11 t = new Teacher11(); t.name = "Dr. Sharma"; t.teach();
    }
}
```

**Output:**
```text
Name: Avantika
Studying: BCA
Name: Dr. Sharma
Teaching: Java Programming
```

---

## Q12. Create Employee with name and ID, Developer extends Employee with programmingLanguage, Manager extends Employee with department.

**Source Code (`Q12_HierarchicalEmployeeDevManager.java`):**
```java
class Employee12 {
    String name; int id;
    void displayEmployee() { System.out.println("ID: " + id + " | Name: " + name); }
}
class Developer12 extends Employee12 {
    String lang = "Java";
    void writeCode() { displayEmployee(); System.out.println("Writing code in " + lang); }
}
class Manager12 extends Employee12 {
    String dept = "Product";
    void conductMeeting() { displayEmployee(); System.out.println("Conducting meeting for " + dept); }
}

public class Q12_HierarchicalEmployeeDevManager {
    public static void main(String[] args) {
        Developer12 dev = new Developer12(); dev.id = 101; dev.name = "Aarav"; dev.writeCode();
        Manager12 mgr = new Manager12(); mgr.id = 102; mgr.name = "Priya"; mgr.conductMeeting();
    }
}
```

**Output:**
```text
ID: 101 | Name: Aarav
Writing code in Java
ID: 102 | Name: Priya
Conducting meeting for Product
```

---

## Q13. Create Animal with makeSound(). Override makeSound() in Dog and Cat using @Override.

**Source Code (`Q13_AnimalSoundOverriding.java`):**
```java
class Animal13 {
    void makeSound() { System.out.println("Some generic animal sound"); }
}
class Dog13 extends Animal13 {
    @Override
    void makeSound() { System.out.println("Dog says: Woof Woof!"); }
}
class Cat13 extends Animal13 {
    @Override
    void makeSound() { System.out.println("Cat says: Meow!"); }
}

public class Q13_AnimalSoundOverriding {
    public static void main(String[] args) {
        Animal13 a1 = new Dog13();
        Animal13 a2 = new Cat13();
        a1.makeSound();
        a2.makeSound();
    }
}
```

**Output:**
```text
Dog says: Woof Woof!
Cat says: Meow!
```

---

## Q14. Create Employee with calculateSalary(). Override calculateSalary() in Manager using a different salary calculation.

**Source Code (`Q14_EmployeeSalaryOverriding.java`):**
```java
class Employee14 {
    double baseSalary = 50000;
    double calculateSalary() { return baseSalary; }
}
class Manager14 extends Employee14 {
    double bonus = 15000;
    @Override
    double calculateSalary() { return baseSalary + bonus; }
}

public class Q14_EmployeeSalaryOverriding {
    public static void main(String[] args) {
        Employee14 e = new Employee14();
        Manager14 m = new Manager14();
        System.out.println("Employee Salary: " + e.calculateSalary());
        System.out.println("Manager Salary: " + m.calculateSalary());
    }
}
```

**Output:**
```text
Employee Salary: 50000.0
Manager Salary: 65000.0
```

---

## Q15. Create Shape with calculateArea(). Override calculateArea() in Circle and Rectangle.

**Source Code (`Q15_ShapeAreaOverriding.java`):**
```java
class Shape15 {
    void calculateArea() { System.out.println("Calculating area..."); }
}
class Circle15 extends Shape15 {
    double r = 5;
    @Override
    void calculateArea() { System.out.println("Circle Area: " + (Math.PI * r * r)); }
}
class Rectangle15 extends Shape15 {
    double l = 6, b = 4;
    @Override
    void calculateArea() { System.out.println("Rectangle Area: " + (l * b)); }
}

public class Q15_ShapeAreaOverriding {
    public static void main(String[] args) {
        Shape15 c = new Circle15();
        Shape15 r = new Rectangle15();
        c.calculateArea();
        r.calculateArea();
    }
}
```

**Output:**
```text
Circle Area: 78.53981633974483
Rectangle Area: 24.0
```

---

## Q16. Create interfaces Camera and MusicPlayer, and class Smartphone implementing both.

**Source Code (`Q16_MultipleInheritanceSmartphone.java`):**
```java
interface Camera { void takePhoto(); }
interface MusicPlayer { void playMusic(); }

class Smartphone implements Camera, MusicPlayer {
    public void takePhoto() { System.out.println("Smartphone taking a 48MP photo."); }
    public void playMusic() { System.out.println("Smartphone playing music."); }
}

public class Q16_MultipleInheritanceSmartphone {
    public static void main(String[] args) {
        Smartphone sp = new Smartphone();
        sp.takePhoto();
        sp.playMusic();
    }
}
```

**Output:**
```text
Smartphone taking a 48MP photo.
Smartphone playing music.
```

---

## Q17. Create interfaces Printer and Scanner, and MultiFunctionMachine implementing both with encapsulated machineName and machineId.

**Source Code (`Q17_MultiFunctionMachine.java`):**
```java
interface Printer { void print(); }
interface ScannerDevice { void scan(); }

class MultiFunctionMachine implements Printer, ScannerDevice {
    private String machineName;
    private int machineId;

    public void setMachineName(String name) { this.machineName = name; }
    public String getMachineName() { return machineName; }
    public void setMachineId(int id) { this.machineId = id; }
    public int getMachineId() { return machineId; }

    public void print() { System.out.println(getMachineName() + " (#" + getMachineId() + ") is printing..."); }
    public void scan() { System.out.println(getMachineName() + " (#" + getMachineId() + ") is scanning..."); }
}

public class Q17_MultiFunctionMachine {
    public static void main(String[] args) {
        MultiFunctionMachine mfm = new MultiFunctionMachine();
        mfm.setMachineName("HP LaserJet Pro");
        mfm.setMachineId(402);
        mfm.print();
        mfm.scan();
    }
}
```

**Output:**
```text
HP LaserJet Pro (#402) is printing...
HP LaserJet Pro (#402) is scanning...
```

---

## Q18. Create Vehicle -> start(), Car extends Vehicle -> drive(), Electric interface -> chargeBattery(), ElectricCar extends Car implements Electric.

**Source Code (`Q18_HybridElectricCar.java`):**
```java
class Vehicle18 { void start() { System.out.println("Vehicle starting."); } }
class Car18 extends Vehicle18 { void drive() { System.out.println("Car driving."); } }
interface Electric18 { void chargeBattery(); }

class ElectricCar18 extends Car18 implements Electric18 {
    public void chargeBattery() { System.out.println("ElectricCar charging battery."); }
}

public class Q18_HybridElectricCar {
    public static void main(String[] args) {
        ElectricCar18 ec = new ElectricCar18();
        ec.start();
        ec.drive();
        ec.chargeBattery();
    }
}
```

**Output:**
```text
Vehicle starting.
Car driving.
ElectricCar charging battery.
```

---

## Q19. Create Employee with encapsulated name and employeeId, interfaces Programmer and Researcher, and Developer extends Employee implements Programmer, Researcher.

**Source Code (`Q19_HybridDeveloper.java`):**
```java
class Employee19 {
    private String name;
    private int employeeId;
    public void setName(String name) { this.name = name; }
    public void setEmployeeId(int id) { this.employeeId = id; }
    public void displayEmployee() { System.out.println("Employee: " + name + " (ID: " + employeeId + ")"); }
}
interface Programmer { void writeCode(); }
interface Researcher { void conductResearch(); }

class Developer19 extends Employee19 implements Programmer, Researcher {
    public void writeCode() { System.out.println("Writing full-stack Java code."); }
    public void conductResearch() { System.out.println("Researching AI model optimization."); }
}

public class Q19_HybridDeveloper {
    public static void main(String[] args) {
        Developer19 dev = new Developer19();
        dev.setName("Avantika Chauhan");
        dev.setEmployeeId(1001);
        dev.displayEmployee();
        dev.writeCode();
        dev.conductResearch();
    }
}
```

**Output:**
```text
Employee: Avantika Chauhan (ID: 1001)
Writing full-stack Java code.
Researching AI model optimization.
```

---

## Q20. Design a complete university employee system demonstrating encapsulation, single, multilevel, hierarchical, and hybrid inheritance, interfaces, super, and @Override.

**Source Code (`Q20_UniversityEmployeeSystem.java`):**
```java
interface Researcher20 {
    void conductResearch();
}

class Employee20 {
    private int employeeId;
    private String employeeName;
    private double salary;

    public Employee20(int id, String name, double salary) {
        this.employeeId = id;
        this.employeeName = name;
        this.salary = salary;
    }

    public int getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public double calculateSalary() { return salary; }

    public void displayDetails() {
        System.out.println("ID: " + employeeId + " | Name: " + employeeName + " | Calculated Salary: " + calculateSalary());
    }
}

class Teacher20 extends Employee20 implements Researcher20 {
    String subject;

    public Teacher20(int id, String name, double salary, String subject) {
        super(id, name, salary);
        this.subject = subject;
    }

    public void teach() { System.out.println(getEmployeeName() + " teaches " + subject); }

    @Override
    public void conductResearch() { System.out.println(getEmployeeName() + " conducts research in " + subject); }

    @Override
    public double calculateSalary() { return super.getSalary() + 5000; }
}

class VisitingTeacher20 extends Teacher20 {
    int hoursWorked;

    public VisitingTeacher20(int id, String name, double ratePerHour, String subject, int hoursWorked) {
        super(id, name, ratePerHour, subject);
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() { return super.getSalary() * hoursWorked; }
}

class Admin20 extends Employee20 {
    String department;

    public Admin20(int id, String name, double salary, String department) {
        super(id, name, salary);
        this.department = department;
    }

    public void manageDepartment() { System.out.println(getEmployeeName() + " manages " + department + " department."); }
}

public class Q20_UniversityEmployeeSystem {
    public static void main(String[] args) {
        Teacher20 t = new Teacher20(1, "Dr. Verma", 60000, "Artificial Intelligence");
        t.displayDetails();
        t.teach();
        t.conductResearch();

        VisitingTeacher20 vt = new VisitingTeacher20(2, "Prof. Nair", 1500, "Data Structures", 20);
        vt.displayDetails();

        Admin20 admin = new Admin20(3, "Mr. Kapoor", 45000, "Examinations");
        admin.displayDetails();
        admin.manageDepartment();
    }
}
```

**Output:**
```text
ID: 1 | Name: Dr. Verma | Calculated Salary: 65000.0
Dr. Verma teaches Artificial Intelligence
Dr. Verma conducts research in Artificial Intelligence
ID: 2 | Name: Prof. Nair | Calculated Salary: 30000.0
ID: 3 | Name: Mr. Kapoor | Calculated Salary: 45000.0
Mr. Kapoor manages Examinations department.
```

---

