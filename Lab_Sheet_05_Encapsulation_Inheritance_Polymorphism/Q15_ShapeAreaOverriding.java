// Question 15: Create Shape with calculateArea(). Override calculateArea() in Circle and Rectangle.

class Shape15 {
    void calculateArea() { System.out.println("Calculating area..."); }
}
class Circle15 extends Shape15 {
    double r = 5;
    @Override
    void calculateArea() { System.out.println("Circle Area: " + (Math.PI * r * r)); }
}
class Rectangle15 extends Shape15 {
    double l = 6, b = 4;
    @Override
    void calculateArea() { System.out.println("Rectangle Area: " + (l * b)); }
}

public class Q15_ShapeAreaOverriding {
    public static void main(String[] args) {
        Shape15 c = new Circle15();
        Shape15 r = new Rectangle15();
        c.calculateArea();
        r.calculateArea();
    }
}
