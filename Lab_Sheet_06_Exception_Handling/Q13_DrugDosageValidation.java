// Question 13: Pharmaceutical drug dosage validation (1 mg - 1000 mg) using InvalidDosageException, NumberFormatException, and finally.

import java.util.Scanner;

class InvalidDosageException extends Exception {
    public InvalidDosageException(String msg) { super(msg); }
}

public class Q13_DrugDosageValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Patient Name: ");
            String patient = sc.nextLine();
            System.out.print("Enter Drug Name: ");
            String drug = sc.nextLine();
            System.out.print("Enter Dosage (mg): ");
            double dosage = Double.parseDouble(sc.nextLine());

            if (dosage <= 0 || dosage > 1000) {
                throw new InvalidDosageException("Dosage " + dosage + "mg is unsafe! Allowed range: 1-1000 mg.");
            }
            System.out.println("Approved: " + dosage + "mg of " + drug + " for " + patient);
        } catch (InvalidDosageException e) {
            System.out.println("Dosage Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Dosage must be numeric.");
        } finally {
            System.out.println("Dosage validation is completed.");
        }
        sc.close();
    }
}
