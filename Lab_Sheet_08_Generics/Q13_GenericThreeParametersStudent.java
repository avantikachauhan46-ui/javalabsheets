// Question 13: Create Student<T, U, V> where T = ID, U = Name and V = Marks. Create at least three student objects.

class StudentRecord<T, U, V> {
    T id; U name; V marks;
    public StudentRecord(T id, U name, V marks) { this.id = id; this.name = name; this.marks = marks; }
    public void display() { System.out.println("ID: " + id + " | Name: " + name + " | Marks: " + marks); }
}

public class Q13_GenericThreeParametersStudent {
    public static void main(String[] args) {
        StudentRecord<Integer, String, Double> s1 = new StudentRecord<>(11, "Avantika", 94.5);
        StudentRecord<Integer, String, Double> s2 = new StudentRecord<>(12, "Saanvi", 89.0);
        StudentRecord<Integer, String, Double> s3 = new StudentRecord<>(22, "Tanisha", 91.2);

        s1.display();
        s2.display();
        s3.display();
    }
}
