// Question 8: Create a class Pen with fields color, type, and a class variable manufacturer. Use local variables to display pen details.

public class Q08_PenClass {
    String color, type;
    static String manufacturer = "Reynolds";

    void display(String c, String t) {
        String lc = c, lt = t;
        color = lc; type = lt;
        System.out.println("Manufacturer: " + manufacturer + " | Color: " + color + " | Type: " + type);
    }

    public static void main(String[] args) {
        Q08_PenClass p = new Q08_PenClass();
        p.display("Blue", "Gel");
    }
}
