// Question 9: Create a class Laptop with fields brand, RAM, and a class variable os = "Windows". Use local variables to display details.

public class Q09_LaptopClass {
    String brand;
    int RAM;
    static String os = "Windows";

    void display(String b, int r) {
        String lb = b;
        int lr = r;
        brand = lb; RAM = lr;
        System.out.println("Laptop: " + brand + " | RAM: " + RAM + "GB | OS: " + os);
    }

    public static void main(String[] args) {
        Q09_LaptopClass l = new Q09_LaptopClass();
        l.display("HP Pavilion", 16);
    }
}
