// Question 4: Create Pair<T, U> to store Employee ID and Employee Name using Integer and String.

class Pair<T, U> {
    T key;
    U value;
    public Pair(T key, U value) { this.key = key; this.value = value; }
    public void show() { System.out.println("Employee ID: " + key + " | Name: " + value); }
}

public class Q04_GenericPairEmployee {
    public static void main(String[] args) {
        Pair<Integer, String> emp = new Pair<>(101, "Avantika Chauhan");
        emp.show();
    }
}
