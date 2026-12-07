// Question 6: Create encapsulated Employee class with private name and salary, and Manager extends Employee with department and displayManager().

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
