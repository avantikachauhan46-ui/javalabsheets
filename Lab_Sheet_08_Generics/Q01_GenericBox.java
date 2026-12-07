// Question 1: Create a generic class Box<T> that stores one value. Create objects for Integer, String and Double and display all three values.

class Box<T> {
    private T value;
    public Box(T value) { this.value = value; }
    public T getValue() { return value; }
}

public class Q01_GenericBox {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>(100);
        Box<String> strBox = new Box<>("Java Generics");
        Box<Double> dblBox = new Box<>(99.95);

        System.out.println("Integer Box: " + intBox.getValue());
        System.out.println("String Box: " + strBox.getValue());
        System.out.println("Double Box: " + dblBox.getValue());
    }
}
