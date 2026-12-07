// Question 4: Append new student information (Name, Roll Number, Marks) to an existing file named students.txt without deleting existing contents.

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Q04_AppendStudentData {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Roll Number: ");
        String roll = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        try (FileWriter fw = new FileWriter("students.txt", true)) {
            fw.write(roll + " | " + name + " | Marks: " + marks + "
");
            System.out.println("Record appended to students.txt successfully.");
        } catch (IOException e) {
            System.out.println("Error appending data: " + e.getMessage());
        }
        sc.close();
    }
}
