// Question 10: Create a class Movie with fields name, genre, rating, and a class variable industry. Display movie details using local variables.

public class Q10_MovieClass {
    String name, genre;
    double rating;
    static String industry = "Bollywood";

    void show(String n, String g, double r) {
        String ln = n, lg = g;
        double lr = r;
        name = ln; genre = lg; rating = lr;
        System.out.println("Industry: " + industry + " | Movie: " + name + " | Genre: " + genre + " | Rating: " + rating);
    }

    public static void main(String[] args) {
        Q10_MovieClass m = new Q10_MovieClass();
        m.show("3 Idiots", "Comedy/Drama", 8.4);
    }
}
