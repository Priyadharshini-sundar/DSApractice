import java.util.*;

public class TransitionPoint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter elements (0s and 1s):");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int tp = findTransition(arr);
        System.out.println("Transition point index: " + tp);
    }

    static int findTransition(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) return i;
        }
        return -1;
    }
}
