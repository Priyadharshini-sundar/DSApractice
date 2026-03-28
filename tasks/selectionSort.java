import java.util.Scanner;

public class selectionSort {
    
    // Function to perform selection sort
    static void selectionSortArray(int[] arr) {
        int n = arr.length;
        
        // For each position in array
        for(int i = 0; i < n - 1; i++) {
            int smallest = i;
            
            // Find the smallest element in remaining array
            for(int j = i + 1; j < n; j++) {
                if(arr[j] < arr[smallest]) {
                    smallest = j;
                }
            }
            
            // Swap smallest with current position
            if(smallest != i) {
                int temp = arr[smallest];
                arr[smallest] = arr[i];
                arr[i] = temp;
            }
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
        
        selectionSortArray(arr);
        displayArray(arr);
        
        scan.close();
    }
}
