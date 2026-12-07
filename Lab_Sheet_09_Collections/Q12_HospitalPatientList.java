// Question 12: Create an ArrayList<String> of patient names and a HashSet<String> of unique patient IDs. Add, remove, search and display the records.

import java.util.ArrayList;
import java.util.HashSet;

public class Q12_HospitalPatientList {
    public static void main(String[] args) {
        ArrayList<String> patientNames = new ArrayList<>();
        HashSet<String> patientIds = new HashSet<>();

        patientNames.add("Aarav"); patientIds.add("P001");
        patientNames.add("Meera"); patientIds.add("P002");
        patientNames.add("Kabir"); patientIds.add("P003");

        System.out.println("Patients: " + patientNames + " | IDs: " + patientIds);
        System.out.println("Contains ID P002? " + patientIds.contains("P002"));

        patientNames.remove("Meera");
        patientIds.remove("P002");
        System.out.println("After removal -> Patients: " + patientNames + " | IDs: " + patientIds);
    }
}
