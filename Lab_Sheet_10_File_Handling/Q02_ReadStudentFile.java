// Question 2: Write a Java program to read the contents of student.txt created in Question 1 and display on console. Handle FileNotFoundException.

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Q02_ReadStudentFile {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("student.txt"))) {
            String line;
            System.out.println("--- Contents of student.txt ---");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: student.txt does not exist!");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
