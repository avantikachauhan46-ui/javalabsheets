// Question 12: Create a class StudentMarks with fields marks1, marks2, marks3, and a class variable universityName. Use local variables to calculate average.

public class Q12_StudentMarksAvg {
    double marks1, marks2, marks3;
    static String universityName = "COER University";

    void calculateAverage(double m1, double m2, double m3) {
        marks1 = m1; marks2 = m2; marks3 = m3;
        double avg = (marks1 + marks2 + marks3) / 3.0;
        System.out.printf("%s | Average Marks: %.2f%n", universityName, avg);
    }

    public static void main(String[] args) {
        Q12_StudentMarksAvg sm = new Q12_StudentMarksAvg();
        sm.calculateAverage(84, 90, 88);
    }
}
