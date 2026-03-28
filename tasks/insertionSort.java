import java.util.Scanner;

public class insertionSort {
    
    // Function to perform insertion sort
    static void insertionSortArray(int[] arr) {
        int n = arr.length;
        
        // Start from second element
        for(int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            
            // Shift elements greater than key to the right
            while(j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            
            // Insert the key at correct position
            arr[j + 1] = key;
        }
    }
    
    // Function to display array
    static void displayArray(int[] arr) {
        System.out.println("Sorted array:");
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Enter size: ");
        int n = scan.nextInt();
        
        int[] arr = new int[n];
        
        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }
        
        insertionSortArray(arr);
        displayArray(arr);
        
        scan.close();
    }
}
