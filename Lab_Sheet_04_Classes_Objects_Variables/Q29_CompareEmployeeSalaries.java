// Question 29: Create a class Employee with fields name, salary, and a class variable organization. Use local variables to compare salaries of two employees.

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
