// Question 5: Create a class Book with fields title, author, price, and a class variable publisher. Use local variables to set and display book details.

public class Q05_BookClass {
    String title, author;
    double price;
    static String publisher = "Oxford Press";

    void setAndShow(String t, String a, double p) {
        String lt = t, la = a;
        double lp = p;
        title = lt; author = la; price = lp;
        System.out.println("Book: " + title + " by " + author + " | Price: Rs." + price + " | Publisher: " + publisher);
    }

    public static void main(String[] args) {
        Q05_BookClass b = new Q05_BookClass();
        b.setAndShow("Effective Java", "Joshua Bloch", 750.0);
    }
}
