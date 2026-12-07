// Question 5: Create a generic class with two type parameters to store Product ID and Product Price. Create at least three product objects.

class ProductPair<K, V> {
    K productId;
    V price;
    public ProductPair(K productId, V price) { this.productId = productId; this.price = price; }
    public void display() { System.out.println("Product ID: " + productId + " | Price: Rs." + price); }
}

public class Q05_ProductPair {
    public static void main(String[] args) {
        ProductPair<Integer, Double> p1 = new ProductPair<>(1, 499.99);
        ProductPair<String, Integer> p2 = new ProductPair<>("SKU-202", 1200);
        ProductPair<Integer, Double> p3 = new ProductPair<>(3, 850.50);

        p1.display();
        p2.display();
        p3.display();
    }
}
