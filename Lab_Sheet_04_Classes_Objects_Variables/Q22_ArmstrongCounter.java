// Question 22: Create a class Armstrong with a method using local variables to check Armstrong number. Add a class variable totalChecks.

public class Q22_ArmstrongCounter {
    static int totalChecks = 0;

    boolean isArmstrong(int num) {
        totalChecks++;
        int temp = num, sum = 0;
        int digits = String.valueOf(num).length();
        while (temp > 0) {
            sum += Math.pow(temp % 10, digits);
            temp /= 10;
        }
        return sum == num;
    }

    public static void main(String[] args) {
        Q22_ArmstrongCounter a = new Q22_ArmstrongCounter();
        System.out.println("153 is Armstrong: " + a.isArmstrong(153));
        System.out.println("Total Checks: " + totalChecks);
    }
}
