import java.util.Scanner;

public class mergeSort {
    
    // Function to merge two sorted arrays
    static void merge(int[] arr, int[] left, int[] right, int leftSize, int rightSize) {
        int i = 0, l = 0, r = 0;
        
        // Merge left and right arrays back into arr
        while(l < leftSize && r < rightSize) {
            if(left[l] <= right[r]) {
                arr[i++] = left[l++];
            } else {
                arr[i++] = right[r++];
            }
        }
        
        // Copy remaining elements from left array
        while(l < leftSize) {
            arr[i++] = left[l++];
        }
        
        // Copy remaining elements from right array
        while(r < rightSize) {
            arr[i++] = right[r++];
        }
    }
    
    // Function to perform merge sort
    static void mergeSort(int[] arr) {
        int n = arr.length;
        
        // Base case: array with 1 or 0 elements is already sorted
        if(n <= 1) {
            return;
        }
        
        // Find middle point
        int middle = n / 2;
        
        // Create left and right arrays
        int[] left = new int[middle];
        int[] right = new int[n - middle];
        
        // Copy data to left array
        for(int i = 0; i < middle; i++) {
            left[i] = arr[i];
        }
        
        // Copy data to right array
        for(int i = middle; i < n; i++) {
            right[i - middle] = arr[i];
        }
        
        // Recursively sort left and right arrays
        mergeSort(left);
        mergeSort(right);
        
        // Merge the sorted arrays
        merge(arr, left, right, middle, n - middle);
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
        
        int[] array = new int[size];
        
        System.out.println("Enter the elements:");
        for(int i = 0; i < size; i++) {
            array[i] = scan.nextInt();
        }
        
        mergeSort(array);
        displayArray(array);
        
        scan.close();
    }
}
