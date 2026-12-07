// Question 9: Accept details of 5 students, store them in student_records.txt, then read and display all records.

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Q09_StudentRecordFile5Students {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (FileWriter fw = new FileWriter("student_records.txt")) {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Enter Roll, Name, Course, Marks for Student " + i + ":");
                String roll = sc.next();
                String name = sc.next();
                String course = sc.next();
                double marks = sc.nextDouble();
                fw.write(roll + "," + name + "," + course + "," + marks + "
");
            }
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }

        System.out.println("
--- Saved Student Records ---");
        try (BufferedReader br = new BufferedReader(new FileReader("student_records.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
        }
        sc.close();
    }
}
