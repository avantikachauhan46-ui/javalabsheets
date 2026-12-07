// Question 1: Create a class Student with private variables name, rollNo, and marks. Create getters, setters, and displayDetails().

public class Q01_StudentEncapsulation {
    private String name;
    private int rollNo;
    private double marks;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getRollNo() { return rollNo; }
    public void setRollNo(int rollNo) { this.rollNo = rollNo; }
    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    public void displayDetails() {
        System.out.println("Name: " + getName() + " | Roll No: " + getRollNo() + " | Marks: " + getMarks());
    }

    public static void main(String[] args) {
        Q01_StudentEncapsulation s = new Q01_StudentEncapsulation();
        s.setName("Avantika Chauhan");
        s.setRollNo(11);
        s.setMarks(92.5);
        s.displayDetails();
    }
}
