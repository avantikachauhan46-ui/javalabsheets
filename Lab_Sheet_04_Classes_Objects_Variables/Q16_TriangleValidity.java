// Question 16: Create a class Triangle with sides a, b, c, and a class variable type = "Scalene/Isosceles/Equilateral". Use local variables to check validity.

public class Q16_TriangleValidity {
    double a, b, c;
    static String type = "Scalene/Isosceles/Equilateral";

    void checkValidity(double s1, double s2, double s3) {
        a = s1; b = s2; c = s3;
        boolean valid = (a + b > c) && (b + c > a) && (a + c > b);
        System.out.println("Possible Types: " + type + " | Triangle Valid: " + valid);
    }

    public static void main(String[] args) {
        Q16_TriangleValidity t = new Q16_TriangleValidity();
        t.checkValidity(5, 5, 8);
    }
}
