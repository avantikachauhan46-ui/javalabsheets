// Question 12: Create Employee with name and ID, Developer extends Employee with programmingLanguage, Manager extends Employee with department.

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
