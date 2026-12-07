// Question 20: Create a Java program to store marks for students where each student has taken a different number of subjects, then display them.

public class Q20_JaggedStudentMarks {
    public static void main(String[] args) {
        int[][] studentMarks = {
            {85, 90},
            {78, 82, 88, 91},
            {95, 89, 93}
        };

        for (int i = 0; i < studentMarks.length; i++) {
            System.out.print("Student " + (i + 1) + " marks: ");
            for (int m : studentMarks[i]) System.out.print(m + " ");
            System.out.println();
        }
    }
}
