// Question 9: Create Vehicle -> start(), stop(), Car extends Vehicle -> drive(), ElectricCar extends Car -> chargeBattery().

class Vehicle9 {
    void start() { System.out.println("Vehicle started."); }
    void stop() { System.out.println("Vehicle stopped."); }
}
class Car9 extends Vehicle9 {
    void drive() { System.out.println("Car is driving."); }
}
class ElectricCar9 extends Car9 {
    void chargeBattery() { System.out.println("Battery charging..."); }
}

public class Q09_MultilevelVehicleCarElectricCar {
    public static void main(String[] args) {
        ElectricCar9 ec = new ElectricCar9();
        ec.start();
        ec.drive();
        ec.chargeBattery();
        ec.stop();
    }
}
