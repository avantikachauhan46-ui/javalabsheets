// Question 20: Design a complete university employee system demonstrating encapsulation, single, multilevel, hierarchical, and hybrid inheritance, interfaces, super, and @Override.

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
