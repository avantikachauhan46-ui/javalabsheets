// Question 2: Create a class Rectangle with instance fields length, breadth, a class variable shapeName = "Rectangle". Write methods with local variables to calculate and display the area.

public class Q02_RectangleClass {
    double length, breadth;
    static String shapeName = "Rectangle";

    void calculateArea(double l, double b) {
        this.length = l;
        this.breadth = b;
        double area = length * breadth;
        System.out.println("Shape: " + shapeName + " | Area: " + area);
    }

    public static void main(String[] args) {
        Q02_RectangleClass r = new Q02_RectangleClass();
        r.calculateArea(12.5, 4.0);
    }
}
