// Question 14: Create Employee with calculateSalary(). Override calculateSalary() in Manager using a different salary calculation.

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
