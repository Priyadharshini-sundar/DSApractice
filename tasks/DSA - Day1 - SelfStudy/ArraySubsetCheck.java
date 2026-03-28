import java.util.*;

public class ArraySubsetCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of first array: ");
        int n = sc.nextInt();
        int[] a1 = new int[n];
        System.out.println("Enter elements of first array:");
        for (int i = 0; i < n; i++) a1[i] = sc.nextInt();

        System.out.print("Enter size of second array: ");
        int m = sc.nextInt();
        int[] a2 = new int[m];
        System.out.println("Enter elements of second array:");
        for (int i = 0; i < m; i++) a2[i] = sc.nextInt();

        if (isSubset(a1, a2)) System.out.println("Yes");
        else System.out.println("No");
    }

    static boolean isSubset(int[] a1, int[] a2) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int x : a1) map.put(x, map.getOrDefault(x, 0) + 1);

        for (int x : a2) {
            if (!map.containsKey(x) || map.get(x) == 0) return false;
            map.put(x, map.get(x) - 1);
        }
        return true;
    }
}
