// Question 10: Create Animal -> eat(), Dog extends Animal -> bark(), Cat extends Animal -> meow().

class Animal10 { void eat() { System.out.println("Animal eats food."); } }
class Dog10 extends Animal10 { void bark() { System.out.println("Dog barks."); } }
class Cat10 extends Animal10 { void meow() { System.out.println("Cat meows."); } }

public class Q10_HierarchicalAnimalDogCat {
    public static void main(String[] args) {
        Dog10 d = new Dog10();
        d.eat(); d.bark();
        Cat10 c = new Cat10();
        c.eat(); c.meow();
    }
}
