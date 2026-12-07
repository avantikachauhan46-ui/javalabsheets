// Question 17: Create a class StudentGrade with fields name, marks, and a class variable passingMarks. Use local variables to assign grade.

public class Q17_StudentGradeClass {
    String name;
    int marks;
    static int passingMarks = 40;

    void assignGrade(String n, int m) {
        name = n; marks = m;
        char grade;
        if (marks >= 90) grade = 'A';
        else if (marks >= 75) grade = 'B';
        else if (marks >= passingMarks) grade = 'C';
        else grade = 'F';
        System.out.println("Student: " + name + " | Marks: " + marks + " | Grade: " + grade);
    }

    public static void main(String[] args) {
        Q17_StudentGradeClass sg = new Q17_StudentGradeClass();
        sg.assignGrade("Riya", 82);
    }
}
