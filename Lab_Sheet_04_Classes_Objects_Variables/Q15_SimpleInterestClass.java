// Question 15: Create a class SimpleInterest with fields principal, rate, time, and a class variable bank. Use local variables to calculate interest.

public class Q15_SimpleInterestClass {
    double principal, rate, time;
    static String bank = "HDFC Bank";

    void compute(double p, double r, double t) {
        principal = p; rate = r; time = t;
        double si = (principal * rate * time) / 100.0;
        System.out.println(bank + " | Simple Interest: Rs. " + si);
    }

    public static void main(String[] args) {
        Q15_SimpleInterestClass s = new Q15_SimpleInterestClass();
        s.compute(20000, 6.5, 3);
    }
}
