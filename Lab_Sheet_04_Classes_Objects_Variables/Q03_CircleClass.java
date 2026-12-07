// Question 3: Create a class Circle with instance field radius, a class variable PI = 3.14. Use local variables to calculate area and circumference.

public class Q03_CircleClass {
    double radius;
    static double PI = 3.14;

    void compute(double r) {
        this.radius = r;
        double area = PI * radius * radius;
        double circumference = 2 * PI * radius;
        System.out.println("Radius: " + radius + " | Area: " + area + " | Circumference: " + circumference);
    }

    public static void main(String[] args) {
        Q03_CircleClass c = new Q03_CircleClass();
        c.compute(5.0);
    }
}
