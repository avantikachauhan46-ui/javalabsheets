// Question 24: Remove duplicate elements from a 1-D array (without using collections).

public class Q24_RemoveDuplicates1D {
    public static void main(String[] args) {
        int[] arr = {10, 20, 20, 30, 40, 40, 50};
        int n = arr.length;
        int[] temp = new int[n];
        int j = 0;

        for (int i = 0; i < n; i++) {
            boolean duplicate = false;
            for (int k = 0; k < j; k++) {
                if (arr[i] == temp[k]) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) temp[j++] = arr[i];
        }

        System.out.print("Array without duplicates: ");
        for (int i = 0; i < j; i++) System.out.print(temp[i] + " ");
        System.out.println();
    }
}
