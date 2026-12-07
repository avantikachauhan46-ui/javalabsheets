// Question 6: Create Employee<T, U> where T represents Employee ID and U represents Employee Name. Add a display() method.

class EmployeeGen<T, U> {
    T empId;
    U empName;
    public EmployeeGen(T empId, U empName) { this.empId = empId; this.empName = empName; }
    public void display() { System.out.println("ID: " + empId + ", Name: " + empName); }
}

public class Q06_GenericEmployeeDisplay {
    public static void main(String[] args) {
        EmployeeGen<Integer, String> e1 = new EmployeeGen<>(501, "Aniket");
        e1.display();
    }
}
