// Question 8: Create Person -> name, Employee extends Person -> employeeId, Manager extends Employee -> department.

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
