// Question 14: Create a class Person with fields name, age and a class variable country. Use local variables to check voting eligibility.

public class Q14_PersonVotingEligibility {
    String name;
    int age;
    static String country = "India";

    void checkEligibility(String n, int a) {
        name = n; age = a;
        boolean eligible = (age >= 18);
        System.out.println(name + " (" + country + ") - Eligible to vote: " + eligible);
    }

    public static void main(String[] args) {
        Q14_PersonVotingEligibility p = new Q14_PersonVotingEligibility();
        p.checkEligibility("Avantika", 20);
    }
}
