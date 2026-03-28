import java.util.Scanner;

public class bubbleSort {
    
    // Function to perform bubble sort
    static void bubbleSortArray(int[] arr) {
        int n = arr.length;
        
        // Outer loop for number of passes
        for(int i = 0; i < n; i++) {
            // Inner loop for comparing adjacent elements
            for(int j = 0; j < n - i - 1; j++) {
                // If current element is greater, swap
                if(arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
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
        
        System.out.println("Enter the elements:");
        for(int i = 0; i < size; i++) {
            arr[i] = scan.nextInt();
        }
        
        bubbleSortArray(arr);
        displayArray(arr);
        
        scan.close();
    }
}
