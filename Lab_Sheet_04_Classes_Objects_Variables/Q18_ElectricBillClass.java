// Question 18: Create a class ElectricBill with a field units and a class variable fixedCharge. Use local variables to calculate total bill.

public class Q18_ElectricBillClass {
    int units;
    static double fixedCharge = 150.0;

    void calculateBill(int u) {
        this.units = u;
        double ratePerUnit = 6.5;
        double totalBill = fixedCharge + (units * ratePerUnit);
        System.out.println("Units: " + units + " | Total Electric Bill: Rs. " + totalBill);
    }

    public static void main(String[] args) {
        Q18_ElectricBillClass eb = new Q18_ElectricBillClass();
        eb.calculateBill(200);
    }
}
