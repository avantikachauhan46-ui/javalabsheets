// Question 2: Create a generic class Result<T> that stores marks. Create Result<Integer> and Result<Double> objects and display the marks.

class Result<T> {
    private T marks;
    public Result(T marks) { this.marks = marks; }
    public void display() { System.out.println("Marks: " + marks); }
}

public class Q02_GenericResult {
    public static void main(String[] args) {
        Result<Integer> r1 = new Result<>(88);
        Result<Double> r2 = new Result<>(91.75);
        r1.display();
        r2.display();
    }
}
