// Question 1: Write a Java program to create a file named student.txt and write Student Name, Roll Number, Course, and Semester into it.

import java.io.FileWriter;
import java.io.IOException;

public class Q01_CreateAndWriteStudentFile {
    public static void main(String[] args) {
        try (FileWriter writer = new FileWriter("student.txt")) {
            writer.write("Student Name: Avantika Chauhan
");
            writer.write("Roll Number: CU-25870011
");
            writer.write("Course: BCA (AI & ML)
");
            writer.write("Semester: III
");
            System.out.println("student.txt created and student details written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
