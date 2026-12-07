// Question 10: Store Employee ID, Name, Department, and Salary in employees.txt, then search by Employee ID.

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Q10_FileBasedEmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (FileWriter fw = new FileWriter("employees.txt")) {
            fw.write("101,Avantika,AI_Research,85000
");
            fw.write("102,Aniket,Cloud_Ops,78000
");
            fw.write("103,Priya,Security,82000
");
        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }

        System.out.print("Enter Employee ID to search: ");
        String searchId = sc.next();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader("employees.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(searchId)) {
                    System.out.println("Record Found -> ID: " + parts[0] + ", Name: " + parts[1] + ", Dept: " + parts[2] + ", Salary: " + parts[3]);
                    found = true;
                    break;
                }
            }
            if (!found) System.out.println("Employee record not found.");
        } catch (FileNotFoundException e) {
            System.out.println("Error: employees.txt not found.");
        } catch (IOException e) {
            System.out.println("Read Error: " + e.getMessage());
        }
        sc.close();
    }
}
