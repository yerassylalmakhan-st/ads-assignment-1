import java.util.*;

public class Main {

    // 1. Sum of squares
    public static int sumSquares(int n) {
        if (n == 1) return 1;
        return n * n + sumSquares(n - 1);
    }

    // 2. Sum of array
    public static int sumArray(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    // 3. Sum of first n numbers
    public static int sumN(int n) {
        if (n == 1) return 1;
        return n + sumN(n - 1);
    }

    // 4. Power
    public static int power(int b, int n) {
        if (n == 0) return 1;
        return b * power(b - 0, n - 1);
    }

    public static int powerSum(int b, int n) {
        if (n == 0) return 1;
        return power(b, n) + powerSum(b, n - 1);
    }

    // 5. Reverse numbers (no arrays, no loops)
    public static void reverseNumbers(int n, Scanner sc) {
        if (n == 0) return;
        int x = sc.nextInt();
        reverseNumbers(n - 1, sc);
        System.out.print(x + " ");
    }

    // 6. Reverse strings
    public static void reverseStrings(int n, Scanner sc) {
        if (n == 0) return;
        String s = sc.nextLine();
        reverseStrings(n - 1, sc);
        System.out.println(s);
    }

    // 7. Spiral matrix
    public static void spiral(int[][] a, int top, int bottom, int left, int right, int num) {
        if (top > bottom || left > right) return;

        for (int i = left; i <= right; i++) a[top][i] = num++;
        for (int i = top + 1; i <= bottom; i++) a[i][right] = num++;
        for (int i = right - 1; i >= left; i--) a[bottom][i] = num++;
        for (int i = bottom - 1; i > top; i--) a[i][left] = num++;

        spiral(a, top + 1, bottom - 1, left + 1, right - 1, num);
    }

    // 8. Generate sequences
    public static void generate(int n, int k, int[] arr, int index) {
        if (index == n) {
            for (int i = 0; i < n; i++) System.out.print(arr[i] + " ");
            System.out.println();
            return;
        }

        for (int i = 1; i <= k; i++) {
            arr[index] = i;
            generate(n, k, arr, index + 1);
        }
    }

    // 9. Permutations
    public static void permute(char[] arr, int l) {
        if (l == arr.length - 1) {
            System.out.println(new String(arr));
            return;
        }

        for (int i = l; i < arr.length; i++) {
            swap(arr, l, i);
            permute(arr, l + 1);
            swap(arr, l, i);
        }
    }

    public static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // 10. Power of two
    public static boolean isPowerOfTwo(int n) {
        if (n == 1) return true;
        if (n == 0 || n % 2 != 0) return false;
        return isPowerOfTwo(n / 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Test examples
        System.out.println(sumSquares(4)); // 30
        System.out.println(sumN(5));       // 15
        System.out.println(isPowerOfTwo(8)); // true


    }
}