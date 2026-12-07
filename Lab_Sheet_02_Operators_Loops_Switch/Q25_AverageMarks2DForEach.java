// Question 25: Create a Java program to calculate the average marks of students stored in a 2D array using a for-each loop.

public class Q25_AverageMarks2DForEach {
    public static void main(String[] args) {
        int[][] marks = {
            {80, 85, 90},
            {70, 75, 80},
            {92, 88, 95}
        };

        int studentNum = 1;
        for (int[] studentMarks : marks) {
            int sum = 0;
            for (int m : studentMarks) {
                sum += m;
            }
            double avg = (double) sum / studentMarks.length;
            System.out.printf("Student %d Average: %.2f%n", studentNum++, avg);
        }
    }
}
