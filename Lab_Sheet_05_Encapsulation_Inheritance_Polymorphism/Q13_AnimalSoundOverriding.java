// Question 13: Create Animal with makeSound(). Override makeSound() in Dog and Cat using @Override.

class Animal13 {
    void makeSound() { System.out.println("Some generic animal sound"); }
}
class Dog13 extends Animal13 {
    @Override
    void makeSound() { System.out.println("Dog says: Woof Woof!"); }
}
class Cat13 extends Animal13 {
    @Override
    void makeSound() { System.out.println("Cat says: Meow!"); }
}

public class Q13_AnimalSoundOverriding {
    public static void main(String[] args) {
        Animal13 a1 = new Dog13();
        Animal13 a2 = new Cat13();
        a1.makeSound();
        a2.makeSound();
    }
}
