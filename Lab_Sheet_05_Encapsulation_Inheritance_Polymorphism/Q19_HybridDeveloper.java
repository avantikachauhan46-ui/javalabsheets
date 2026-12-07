// Question 19: Create Employee with encapsulated name and employeeId, interfaces Programmer and Researcher, and Developer extends Employee implements Programmer, Researcher.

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
