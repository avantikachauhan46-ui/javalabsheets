// Question 4: Create a class Employee with instance fields empId, salary, and a class variable companyName. Display employee details using local variables.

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
