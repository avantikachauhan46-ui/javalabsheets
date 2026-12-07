# Lab Sheet 03 Arrays 1D 2D 3D Jagged — Source Code & Output

## Q1. Write a Java program to input and display 5 integers using a 1-D array.

**Source Code (`Q01_InputDisplay1D.java`):**
```java
import java.util.Scanner;

public class Q01_InputDisplay1D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.print("Enter 5 integers: ");
        for (int i = 0; i < 5; i++) arr[i] = sc.nextInt();

        System.out.print("Array elements: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
        sc.close();
    }
}
```

**Output:**
```text
Enter 5 integers: 10 20 30 40 50
Array elements: 10 20 30 40 50 
```

---

## Q2. Create a Java program to input 10 integers and display them in reverse order.

**Source Code (`Q02_Reverse1DArray.java`):**
```java
import java.util.Scanner;

public class Q02_Reverse1DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        System.out.print("Enter 10 integers: ");
        for (int i = 0; i < 10; i++) arr[i] = sc.nextInt();

        System.out.print("Reverse order: ");
        for (int i = 9; i >= 0; i--) System.out.print(arr[i] + " ");
        System.out.println();
        sc.close();
    }
}
```

**Output:**
```text
Enter 10 integers: 1 2 3 4 5 6 7 8 9 10
Reverse order: 10 9 8 7 6 5 4 3 2 1 
```

---

## Q3. Write a Java program to find the sum of all elements in a 1-D array.

**Source Code (`Q03_Sum1DArray.java`):**
```java
public class Q03_Sum1DArray {
    public static void main(String[] args) {
        int[] arr = {12, 25, 33, 10, 20};
        int sum = 0;
        for (int x : arr) sum += x;
        System.out.println("Sum of array elements: " + sum);
    }
}
```

**Output:**
```text
Sum of array elements: 100
```

---

## Q4. Create a Java program to find the maximum element in an array.

**Source Code (`Q04_Max1DArray.java`):**
```java
public class Q04_Max1DArray {
    public static void main(String[] args) {
        int[] arr = {14, 78, 23, 95, 41};
        int max = arr[0];
        for (int x : arr) {
            if (x > max) max = x;
        }
        System.out.println("Maximum element: " + max);
    }
}
```

**Output:**
```text
Maximum element: 95
```

---

## Q5. Write a Java program to count even and odd numbers in an array.

**Source Code (`Q05_CountEvenOddArray.java`):**
```java
public class Q05_CountEvenOddArray {
    public static void main(String[] args) {
        int[] arr = {11, 22, 33, 44, 55, 66};
        int even = 0, odd = 0;
        for (int x : arr) {
            if (x % 2 == 0) even++;
            else odd++;
        }
        System.out.println("Even count: " + even + ", Odd count: " + odd);
    }
}
```

**Output:**
```text
Even count: 3, Odd count: 3
```

---

## Q6. Create a Java program to copy all elements from one array to another.

**Source Code (`Q06_CopyArray.java`):**
```java
import java.util.Arrays;

public class Q06_CopyArray {
    public static void main(String[] args) {
        int[] src = {5, 10, 15, 20, 25};
        int[] dest = new int[src.length];

        for (int i = 0; i < src.length; i++) {
            dest[i] = src[i];
        }
        System.out.println("Copied array: " + Arrays.toString(dest));
    }
}
```

**Output:**
```text
Copied array: [5, 10, 15, 20, 25]
```

---

## Q7. Write a Java program to input and display elements of a 3x3 matrix.

**Source Code (`Q07_Matrix3x3InputDisplay.java`):**
```java
import java.util.Scanner;

public class Q07_Matrix3x3InputDisplay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] mat = new int[3][3];
        System.out.println("Enter 9 elements for 3x3 matrix:");
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                mat[i][j] = sc.nextInt();

        System.out.println("Matrix:");
        for (int[] row : mat) {
            for (int val : row) System.out.print(val + "	");
            System.out.println();
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter 9 elements for 3x3 matrix:
1 2 3 4 5 6 7 8 9
Matrix:
1	2	3	
4	5	6	
7	8	9	
```

---

## Q8. Create a Java program to find the sum of all elements in a matrix.

**Source Code (`Q08_MatrixSumAll.java`):**
```java
public class Q08_MatrixSumAll {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int sum = 0;
        for (int[] row : mat)
            for (int val : row)
                sum += val;
        System.out.println("Sum of all matrix elements: " + sum);
    }
}
```

**Output:**
```text
Sum of all matrix elements: 45
```

---

## Q9. Write a Java program to find the sum of each row in a matrix.

**Source Code (`Q09_MatrixRowSum.java`):**
```java
public class Q09_MatrixRowSum {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        for (int i = 0; i < mat.length; i++) {
            int rowSum = 0;
            for (int j = 0; j < mat[i].length; j++) rowSum += mat[i][j];
            System.out.println("Sum of Row " + (i + 1) + ": " + rowSum);
        }
    }
}
```

**Output:**
```text
Sum of Row 1: 6
Sum of Row 2: 15
Sum of Row 3: 24
```

---

## Q10. Create a Java program to find the sum of each column in a matrix.

**Source Code (`Q10_MatrixColSum.java`):**
```java
public class Q10_MatrixColSum {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        for (int j = 0; j < mat[0].length; j++) {
            int colSum = 0;
            for (int i = 0; i < mat.length; i++) colSum += mat[i][j];
            System.out.println("Sum of Column " + (j + 1) + ": " + colSum);
        }
    }
}
```

**Output:**
```text
Sum of Column 1: 12
Sum of Column 2: 15
Sum of Column 3: 18
```

---

## Q11. Write a Java program to transpose a matrix.

**Source Code (`Q11_MatrixTranspose.java`):**
```java
public class Q11_MatrixTranspose {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}};
        int[][] trans = new int[3][2];

        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 3; j++)
                trans[j][i] = mat[i][j];

        System.out.println("Transposed Matrix:");
        for (int[] row : trans) {
            for (int v : row) System.out.print(v + " ");
            System.out.println();
        }
    }
}
```

**Output:**
```text
Transposed Matrix:
1 4 
2 5 
3 6 
```

---

## Q12. Create a Java program to add two matrices of the same size.

**Source Code (`Q12_MatrixAddition.java`):**
```java
public class Q12_MatrixAddition {
    public static void main(String[] args) {
        int[][] a = {{1, 2}, {3, 4}};
        int[][] b = {{5, 6}, {7, 8}};
        int[][] c = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                c[i][j] = a[i][j] + b[i][j];
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }
}
```

**Output:**
```text
6 8 
10 12 
```

---

## Q13. Write a Java program to multiply two matrices (basic case with 3x3 matrices).

**Source Code (`Q13_MatrixMultiplication3x3.java`):**
```java
public class Q13_MatrixMultiplication3x3 {
    public static void main(String[] args) {
        int[][] a = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] b = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};
        int[][] c = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    c[i][j] += a[i][k] * b[k][j];
                }
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }
}
```

**Output:**
```text
1 2 3 
4 5 6 
7 8 9 
```

---

## Q14. Write a Java program to input and display elements of a 2x2x2 3-D array.

**Source Code (`Q14_Array3DInputDisplay.java`):**
```java
import java.util.Scanner;

public class Q14_Array3DInputDisplay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][][] arr = new int[2][2][2];
        System.out.println("Enter 8 elements for 2x2x2 3D array:");
        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 2; j++)
                for (int k = 0; k < 2; k++)
                    arr[i][j][k] = sc.nextInt();

        for (int i = 0; i < 2; i++) {
            System.out.println("Layer " + i + ":");
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 2; k++) System.out.print(arr[i][j][k] + " ");
                System.out.println();
            }
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter 8 elements for 2x2x2 3D array:
1 2 3 4 5 6 7 8
Layer 0:
1 2 
3 4 
Layer 1:
5 6 
7 8 
```

---

## Q15. Create a Java program to find the sum of all elements in a 3-D array.

**Source Code (`Q15_Sum3DArray.java`):**
```java
public class Q15_Sum3DArray {
    public static void main(String[] args) {
        int[][][] arr = {{{1, 2}, {3, 4}}, {{5, 6}, {7, 8}}};
        int sum = 0;
        for (int[][] layer : arr)
            for (int[] row : layer)
                for (int val : row)
                    sum += val;
        System.out.println("Sum of 3D array: " + sum);
    }
}
```

**Output:**
```text
Sum of 3D array: 36
```

---

## Q16. Write a Java program to count positive and negative numbers in a 3-D array.

**Source Code (`Q16_CountPosNeg3DArray.java`):**
```java
public class Q16_CountPosNeg3DArray {
    public static void main(String[] args) {
        int[][][] arr = {{{1, -2}, {3, -4}}, {{-5, 6}, {7, 8}}};
        int pos = 0, neg = 0;
        for (int[][] l : arr)
            for (int[] r : l)
                for (int v : r) {
                    if (v > 0) pos++;
                    else if (v < 0) neg++;
                }
        System.out.println("Positive: " + pos + ", Negative: " + neg);
    }
}
```

**Output:**
```text
Positive: 5, Negative: 3
```

---

## Q17. Create a Java program to find the maximum element in a 3-D array.

**Source Code (`Q17_Max3DArray.java`):**
```java
public class Q17_Max3DArray {
    public static void main(String[] args) {
        int[][][] arr = {{{12, 45}, {23, 89}}, {{34, 67}, {91, 10}}};
        int max = arr[0][0][0];
        for (int[][] l : arr)
            for (int[] r : l)
                for (int v : r)
                    if (v > max) max = v;
        System.out.println("Max in 3D array: " + max);
    }
}
```

**Output:**
```text
Max in 3D array: 91
```

---

## Q18. Write a Java program to search for an element in a 3-D array and display its position.

**Source Code (`Q18_Search3DArray.java`):**
```java
import java.util.Scanner;

public class Q18_Search3DArray {
    public static void main(String[] args) {
        int[][][] arr = {{{10, 20}, {30, 40}}, {{50, 60}, {70, 80}}};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                for (int k = 0; k < arr[i][j].length; k++) {
                    if (arr[i][j][k] == key) {
                        System.out.println("Found at index [" + i + "][" + j + "][" + k + "]");
                        found = true;
                    }
                }
            }
        }
        if (!found) System.out.println("Element not found.");
        sc.close();
    }
}
```

**Output:**
```text
Enter element to search: 60
Found at index [1][0][1]
```

---

## Q19. Write a Java program to create and display a jagged array with 3 rows of different lengths.

**Source Code (`Q19_JaggedArray3Rows.java`):**
```java
public class Q19_JaggedArray3Rows {
    public static void main(String[] args) {
        int[][] jagged = {
            {1, 2},
            {3, 4, 5, 6},
            {7, 8, 9}
        };

        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println();
        }
    }
}
```

**Output:**
```text
1 2 
3 4 5 6 
7 8 9 
```

---

## Q20. Create a Java program to store marks for students where each student has taken a different number of subjects, then display them.

**Source Code (`Q20_JaggedStudentMarks.java`):**
```java
public class Q20_JaggedStudentMarks {
    public static void main(String[] args) {
        int[][] studentMarks = {
            {85, 90},
            {78, 82, 88, 91},
            {95, 89, 93}
        };

        for (int i = 0; i < studentMarks.length; i++) {
            System.out.print("Student " + (i + 1) + " marks: ");
            for (int m : studentMarks[i]) System.out.print(m + " ");
            System.out.println();
        }
    }
}
```

**Output:**
```text
Student 1 marks: 85 90 
Student 2 marks: 78 82 88 91 
Student 3 marks: 95 89 93 
```

---

## Q21. Write a program to rotate an array to the left by one position.

**Source Code (`Q21_RotateArrayLeftOne.java`):**
```java
import java.util.Arrays;

public class Q21_RotateArrayLeftOne {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int first = arr[0];
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = first;
        System.out.println("Left rotated array: " + Arrays.toString(arr));
    }
}
```

**Output:**
```text
Left rotated array: [20, 30, 40, 50, 10]
```

---

## Q22. Count how many times each element appears in a 1-D array.

**Source Code (`Q22_ElementFrequency1D.java`):**
```java
public class Q22_ElementFrequency1D {
    public static void main(String[] args) {
        int[] arr = {10, 20, 10, 30, 20, 10};
        boolean[] visited = new boolean[arr.length];

        for (int i = 0; i < arr.length; i++) {
            if (visited[i]) continue;
            int count = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    visited[j] = true;
                    count++;
                }
            }
            System.out.println(arr[i] + " occurs " + count + " times");
        }
    }
}
```

**Output:**
```text
10 occurs 3 times
20 occurs 2 times
30 occurs 1 times
```

---

## Q23. Find the second largest element in a 1-D array.

**Source Code (`Q23_SecondLargest1D.java`):**
```java
public class Q23_SecondLargest1D {
    public static void main(String[] args) {
        int[] arr = {12, 35, 1, 10, 34, 1};
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;

        for (int x : arr) {
            if (x > first) {
                second = first;
                first = x;
            } else if (x > second && x != first) {
                second = x;
            }
        }
        System.out.println("Second largest element: " + second);
    }
}
```

**Output:**
```text
Second largest element: 34
```

---

## Q24. Remove duplicate elements from a 1-D array (without using collections).

**Source Code (`Q24_RemoveDuplicates1D.java`):**
```java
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
```

**Output:**
```text
Array without duplicates: 10 20 30 40 50 
```

---

## Q25. Find the sum of the main diagonal and secondary diagonal elements of a square matrix.

**Source Code (`Q25_DiagonalSumsMatrix.java`):**
```java
public class Q25_DiagonalSumsMatrix {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int mainSum = 0, secSum = 0;
        int n = mat.length;

        for (int i = 0; i < n; i++) {
            mainSum += mat[i][i];
            secSum += mat[i][n - 1 - i];
        }
        System.out.println("Main Diagonal Sum: " + mainSum);
        System.out.println("Secondary Diagonal Sum: " + secSum);
    }
}
```

**Output:**
```text
Main Diagonal Sum: 15
Secondary Diagonal Sum: 15
```

---

## Q26. Display the upper and lower triangular parts of a square matrix separately.

**Source Code (`Q26_UpperLowerTriangular.java`):**
```java
public class Q26_UpperLowerTriangular {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int n = mat.length;

        System.out.println("Upper Triangular:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) System.out.print((j >= i ? mat[i][j] : 0) + " ");
            System.out.println();
        }

        System.out.println("Lower Triangular:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) System.out.print((j <= i ? mat[i][j] : 0) + " ");
            System.out.println();
        }
    }
}
```

**Output:**
```text
Upper Triangular:
1 2 3 
0 5 6 
0 0 9 
Lower Triangular:
1 0 0 
4 5 0 
7 8 9 
```

---

## Q27. Print only the boundary elements of a matrix.

**Source Code (`Q27_MatrixBoundaryElements.java`):**
```java
public class Q27_MatrixBoundaryElements {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int rows = mat.length, cols = mat[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (i == 0 || i == rows - 1 || j == 0 || j == cols - 1)
                    System.out.print(mat[i][j] + " ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
}
```

**Output:**
```text
1 2 3 
4   6 
7 8 9 
```

---

## Q28. Search for an element in a 2-D array and display its row & column position.

**Source Code (`Q28_Search2DMatrix.java`):**
```java
import java.util.Scanner;

public class Q28_Search2DMatrix {
    public static void main(String[] args) {
        int[][] mat = {{11, 22, 33}, {44, 55, 66}, {77, 88, 99}};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] == key) {
                    System.out.println("Found at Row " + i + ", Column " + j);
                    found = true;
                }
            }
        }
        if (!found) System.out.println("Element not found.");
        sc.close();
    }
}
```

**Output:**
```text
Enter element to search: 55
Found at Row 1, Column 1
```

---

## Q29. Sort the elements of each row in a jagged array.

**Source Code (`Q29_SortJaggedRows.java`):**
```java
import java.util.Arrays;

public class Q29_SortJaggedRows {
    public static void main(String[] args) {
        int[][] jagged = {
            {9, 2, 5},
            {8, 1, 7, 3},
            {6, 4}
        };

        for (int i = 0; i < jagged.length; i++) {
            Arrays.sort(jagged[i]);
            System.out.println("Sorted Row " + i + ": " + Arrays.toString(jagged[i]));
        }
    }
}
```

**Output:**
```text
Sorted Row 0: [2, 5, 9]
Sorted Row 1: [1, 3, 7, 8]
Sorted Row 2: [4, 6]
```

---

## Q30. Check if a given matrix is a sparse matrix (more zero elements than non-zero).

**Source Code (`Q30_SparseMatrixCheck.java`):**
```java
public class Q30_SparseMatrixCheck {
    public static void main(String[] args) {
        int[][] mat = {{0, 0, 3}, {0, 0, 0}, {4, 0, 0}};
        int zeros = 0, nonZeros = 0;

        for (int[] row : mat) {
            for (int val : row) {
                if (val == 0) zeros++;
                else nonZeros++;
            }
        }

        if (zeros > nonZeros) System.out.println("Matrix is a Sparse Matrix.");
        else System.out.println("Matrix is NOT a Sparse Matrix.");
    }
}
```

**Output:**
```text
Matrix is a Sparse Matrix.
```

---

