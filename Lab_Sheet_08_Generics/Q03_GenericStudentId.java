// Question 3: Create a generic class Student<T> where T represents the student ID. Create a Student<Integer> object and display the ID.

class StudentGen<T> {
    private T studentId;
    public StudentGen(T studentId) { this.studentId = studentId; }
    public T getStudentId() { return studentId; }
}

public class Q03_GenericStudentId {
    public static void main(String[] args) {
        StudentGen<Integer> s = new StudentGen<>(25870011);
        System.out.println("Student ID: " + s.getStudentId());
    }
}
