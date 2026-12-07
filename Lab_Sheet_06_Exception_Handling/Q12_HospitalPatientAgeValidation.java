// Question 12: Hospital patient registration validating age (0-120) using InvalidPatientAgeException and handling NumberFormatException.

import java.util.Scanner;

class InvalidPatientAgeException extends Exception {
    public InvalidPatientAgeException(String msg) { super(msg); }
}

public class Q12_HospitalPatientAgeValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter patient name: ");
            String name = sc.nextLine();
            System.out.print("Enter patient age: ");
            int age = Integer.parseInt(sc.nextLine());

            if (age < 0 || age > 120) {
                throw new InvalidPatientAgeException("Age " + age + " is invalid. Must be 0-120.");
            }
            System.out.println("Patient " + name + " (Age " + age + ") registered successfully.");
        } catch (InvalidPatientAgeException e) {
            System.out.println("Validation Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Age must be a valid integer.");
        }
        sc.close();
    }
}
