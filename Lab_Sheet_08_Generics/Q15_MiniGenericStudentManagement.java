// Question 15: Create a mini student management program using Student<T, U, V>, ArrayList, add(), get(), size(), contains(), loops, and type safety.

import java.util.ArrayList;
import java.util.Objects;

class ManagedStudent<T, U, V> {
    private T id;
    private U name;
    private V marks;

    public ManagedStudent(T id, U name, V marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public T getId() { return id; }
    public U getName() { return name; }
    public V getMarks() { return marks; }

    @Override
    public String toString() {
        return "Student[ID=" + id + ", Name=" + name + ", Marks=" + marks + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ManagedStudent)) return false;
        ManagedStudent<?, ?, ?> that = (ManagedStudent<?, ?, ?>) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name);
    }
}

public class Q15_MiniGenericStudentManagement {
    public static void main(String[] args) {
        ArrayList<ManagedStudent<Integer, String, Double>> roster = new ArrayList<>();

        roster.add(new ManagedStudent<>(11, "Avantika Chauhan", 95.0));
        roster.add(new ManagedStudent<>(12, "Saanvi Chauhan", 88.5));
        roster.add(new ManagedStudent<>(22, "Tanisha Bhardwaj", 91.0));
        roster.add(new ManagedStudent<>(26, "Vanshika Gulati", 87.5));
        roster.add(new ManagedStudent<>(76, "Riya Sharma", 90.0));

        System.out.println("=== All Students (" + roster.size() + ") ===");
        for (int i = 0; i < roster.size(); i++) {
            System.out.println(roster.get(i));
        }

        ManagedStudent<Integer, String, Double> searchTarget = new ManagedStudent<>(11, "Avantika Chauhan", 95.0);
        System.out.println("
Contains Avantika Chauhan? " + roster.contains(searchTarget));
    }
}
