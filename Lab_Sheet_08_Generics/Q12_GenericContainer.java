// Question 12: Create Container<T> with add() and get() methods. Test it using Integer, String and Double.

class Container<T> {
    private T item;
    public void add(T item) { this.item = item; }
    public T get() { return item; }
}

public class Q12_GenericContainer {
    public static void main(String[] args) {
        Container<Integer> c1 = new Container<>(); c1.add(555);
        Container<String> c2 = new Container<>(); c2.add("Container Item");
        Container<Double> c3 = new Container<>(); c3.add(45.67);

        System.out.println(c1.get() + " | " + c2.get() + " | " + c3.get());
    }
}
