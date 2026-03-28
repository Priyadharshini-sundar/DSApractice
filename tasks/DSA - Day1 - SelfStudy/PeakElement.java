import java.util.*;

public class PeakElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int peakIndex = findPeak(arr);
        System.out.println("Index of a peak element: " + peakIndex);
    }

    static int findPeak(int[] arr) {
        int n = arr.length;
        if (n == 0) return -1;
        if (n == 1) return 0;

        for (int i = 0; i < n; i++) {
            boolean left = (i == 0) || (arr[i] >= arr[i - 1]);
            boolean right = (i == n - 1) || (arr[i] >= arr[i + 1]);
            if (left && right) return i;
        }
        return -1;
    }
}
