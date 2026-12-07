// Question 18: Create Vehicle -> start(), Car extends Vehicle -> drive(), Electric interface -> chargeBattery(), ElectricCar extends Car implements Electric.

class Vehicle18 { void start() { System.out.println("Vehicle starting."); } }
class Car18 extends Vehicle18 { void drive() { System.out.println("Car driving."); } }
interface Electric18 { void chargeBattery(); }

class ElectricCar18 extends Car18 implements Electric18 {
    public void chargeBattery() { System.out.println("ElectricCar charging battery."); }
}

public class Q18_HybridElectricCar {
    public static void main(String[] args) {
        ElectricCar18 ec = new ElectricCar18();
        ec.start();
        ec.drive();
        ec.chargeBattery();
    }
}
