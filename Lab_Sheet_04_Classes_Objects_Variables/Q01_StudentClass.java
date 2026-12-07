// Question 1: Create a class Student with instance fields name, age and a class variable count to track number of students. Use local variables to assign values and display details.

public class Q01_StudentClass {
    String name;
    int age;
    static int count = 0;

    void setAndDisplay(String n, int a) {
        String localName = n;
        int localAge = a;
        this.name = localName;
        this.age = localAge;
        count++;
        System.out.println("Student Name: " + name + ", Age: " + age + ", Total Students: " + count);
    }

    public static void main(String[] args) {
        Q01_StudentClass s1 = new Q01_StudentClass();
        s1.setAndDisplay("Avantika", 20);
        Q01_StudentClass s2 = new Q01_StudentClass();
        s2.setAndDisplay("Saanvi", 19);
    }
}
