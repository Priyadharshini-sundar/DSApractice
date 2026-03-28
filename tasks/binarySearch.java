import java.util.Scanner;

public class binarySearch {
    
    // Function to perform binary search
    static int binarySearchArray(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        
        while(low <= high) {
            int mid = (low + high) / 2;
            
            if(arr[mid] == target) {
                return mid;  // Element found
            } else if(arr[mid] < target) {
                low = mid + 1;  // Search in right half
            } else {
                high = mid - 1;  // Search in left half
            }
        }
        
        return -1;  // Element not found
    }
    
    // Function to display array
    static void displayArray(int[] arr) {
        System.out.print("Sorted array: ");
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Enter the size: ");
        int size = scan.nextInt();
        
        int[] arr = new int[size];
        
        System.out.println("Enter sorted elements:");
        for(int i = 0; i < size; i++) {
            arr[i] = scan.nextInt();
        }
        
        displayArray(arr);
        
        System.out.print("Enter the target value: ");
        int target = scan.nextInt();
        
        int result = binarySearchArray(arr, target);
        
        if(result == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("Element found at index: " + result);
        }
        
        scan.close();
    }
}
