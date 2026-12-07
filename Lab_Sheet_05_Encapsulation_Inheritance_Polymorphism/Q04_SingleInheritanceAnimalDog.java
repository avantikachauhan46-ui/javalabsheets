// Question 4: Create parent class Animal with eat() and sleep(), and child class Dog extends Animal with bark().

class Animal4 {
    void eat() { System.out.println("Animal is eating."); }
    void sleep() { System.out.println("Animal is sleeping."); }
}

class Dog4 extends Animal4 {
    void bark() { System.out.println("Dog is barking."); }
}

public class Q04_SingleInheritanceAnimalDog {
    public static void main(String[] args) {
        Dog4 d = new Dog4();
        d.eat();
        d.sleep();
        d.bark();
    }
}
