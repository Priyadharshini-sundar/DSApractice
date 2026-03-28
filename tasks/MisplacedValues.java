import java.util.Scanner;

public class MisplacedValues {
    
    // Function to copy array
    static void copyArray(int[] source, int[] dest, int size) {
        for(int i = 0; i < size; i++) {
            dest[i] = source[i];
        }
    }
    
    // Function to sort array using bubble sort
    static void sortArray(int[] arr) {
        int n = arr.length;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n - i - 1; j++) {
                if(arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    
    // Function to find and display misplaced values
    static void findMisplaced(int[] original, int[] sorted) {
        System.out.print("Misplaced values: ");
        boolean found = false;
        
        for(int i = 0; i < original.length; i++) {
            if(original[i] != sorted[i]) {
                System.out.print(original[i] + " ");
                found = true;
            }
        }
        
        if(!found) {
            System.out.print("None");
        }
        System.out.println();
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
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        displayArray(arr);
        
        int[] sorted = new int[n];
        copyArray(arr, sorted, n);
        sortArray(sorted);
        
        System.out.println("After sorting:");
        displayArray(sorted);
        
        findMisplaced(arr, sorted);
        
        sc.close();
    }
}
