// Question 11: Create Person with name and displayName(), Student extends Person with course and study(), Teacher extends Person with subject and teach().

class Person11 {
    String name;
    void displayName() { System.out.println("Name: " + name); }
}
class Student11 extends Person11 {
    String course = "BCA";
    void study() { displayName(); System.out.println("Studying: " + course); }
}
class Teacher11 extends Person11 {
    String subject = "Java Programming";
    void teach() { displayName(); System.out.println("Teaching: " + subject); }
}

public class Q11_HierarchicalPersonStudentTeacher {
    public static void main(String[] args) {
        Student11 s = new Student11(); s.name = "Avantika"; s.study();
        Teacher11 t = new Teacher11(); t.name = "Dr. Sharma"; t.teach();
    }
}
