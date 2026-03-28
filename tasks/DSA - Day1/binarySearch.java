import java.util.Scanner;

public class binarySearch {

    static int search(int arr[], int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target)
                return mid;
            else if (arr[mid] < target)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return -1;  
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the size: ");
        int size = scan.nextInt();

        int arr[] = new int[size];

        System.out.println("Enter sorted elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = scan.nextInt();
        }

        System.out.print("Enter the target value: ");
        int target = scan.nextInt();

        int result = search(arr, target);

        if (result != -1)
            System.out.println(result);
        else
            System.out.println(-1);

        scan.close();
    }
}
