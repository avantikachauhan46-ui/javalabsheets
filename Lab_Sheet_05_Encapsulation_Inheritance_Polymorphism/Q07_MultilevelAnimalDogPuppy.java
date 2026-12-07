// Question 7: Create three classes: Animal -> eat(), Dog extends Animal -> bark(), Puppy extends Dog -> play().

class Animal7 { void eat() { System.out.println("Eating..."); } }
class Dog7 extends Animal7 { void bark() { System.out.println("Barking..."); } }
class Puppy7 extends Dog7 { void play() { System.out.println("Playing..."); } }

public class Q07_MultilevelAnimalDogPuppy {
    public static void main(String[] args) {
        Puppy7 p = new Puppy7();
        p.eat();
        p.bark();
        p.play();
    }
}
