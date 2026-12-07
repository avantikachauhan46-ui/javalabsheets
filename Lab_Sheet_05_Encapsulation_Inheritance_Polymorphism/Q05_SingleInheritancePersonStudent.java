// Question 5: Create Person with name, age, displayPerson(), and Student extends Person with rollNo, course, displayStudent().

class Person5 {
    String name;
    int age;
    void displayPerson() { System.out.println("Name: " + name + ", Age: " + age); }
}

class Student5 extends Person5 {
    int rollNo;
    String course;
    void displayStudent() {
        displayPerson();
        System.out.println("Roll No: " + rollNo + ", Course: " + course);
    }
}

public class Q05_SingleInheritancePersonStudent {
    public static void main(String[] args) {
        Student5 s = new Student5();
        s.name = "Avantika";
        s.age = 20;
        s.rollNo = 11;
        s.course = "BCA AI & ML";
        s.displayStudent();
    }
}
