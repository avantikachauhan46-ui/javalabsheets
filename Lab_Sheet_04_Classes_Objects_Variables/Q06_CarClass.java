// Question 6: Create a class Car with fields brand, mileage, and a class variable wheels = 4. Display details using local variables.

public class Q06_CarClass {
    String brand;
    double mileage;
    static int wheels = 4;

    void show(String b, double m) {
        String lb = b;
        double lm = m;
        brand = lb; mileage = lm;
        System.out.println("Car: " + brand + " | Mileage: " + mileage + " km/l | Wheels: " + wheels);
    }

    public static void main(String[] args) {
        Q06_CarClass c = new Q06_CarClass();
        c.show("Hyundai Creta", 18.5);
    }
}
