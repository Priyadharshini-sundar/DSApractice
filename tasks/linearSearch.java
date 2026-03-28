import java.util.Scanner;

public class linearSearch {
    
    // Function to search for target element
    static int linearSearchArray(int[] arr, int target) {
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == target) {
                return i;  // Return index if found
            }
        }
        return -1;  // Return -1 if not found
    }
    
    // Function to display array
    static void displayArray(int[] arr) {
        System.out.print("Array: ");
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
        
        System.out.println("Enter the elements:");
        for(int i = 0; i < size; i++) {
            arr[i] = scan.nextInt();
        }
        
        displayArray(arr);
        
        System.out.print("Enter the target value to search: ");
        int target = scan.nextInt();
        
        int result = linearSearchArray(arr, target);
        
        if(result == -1) {
            System.out.println("Element not found in the array");
        } else {
            System.out.println("Element found at index: " + result);
        }
        
        scan.close();
    }
}
