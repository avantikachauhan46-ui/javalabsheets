// Question 19: Create a class Product with fields id, name, price, and a class variable discountRate. Use local variables to calculate final price.

public class Q19_ProductDiscountClass {
    int id;
    String name;
    double price;
    static double discountRate = 10.0; // 10%

    void displayFinalPrice(int pid, String pname, double pprice) {
        id = pid; name = pname; price = pprice;
        double discountAmt = price * (discountRate / 100.0);
        double finalPrice = price - discountAmt;
        System.out.println("Product: " + name + " | Original: " + price + " | Final Price: " + finalPrice);
    }

    public static void main(String[] args) {
        Q19_ProductDiscountClass p = new Q19_ProductDiscountClass();
        p.displayFinalPrice(1, "Wireless Mouse", 1200.0);
    }
}
