// Question 3: Create an Employee class with private employeeId, employeeName, and salary. Validate salary between 0 and 1,000,000 inside setter.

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
