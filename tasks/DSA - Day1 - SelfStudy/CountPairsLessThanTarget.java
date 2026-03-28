import java.util.*;

public class CountPairsLessThanTarget {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] nums = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) nums[i] = sc.nextInt();

        System.out.print("Enter target: ");
        int target = sc.nextInt();

        int count = countPairs(nums, target);
        System.out.println("Number of pairs with sum less than target: " + count);
    }

    static int countPairs(int[] nums, int target) {
        int n = nums.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] + nums[j] < target) count++;
            }
        }
        return count;
    }
}
