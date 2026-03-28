import java.util.Scanner;

public class removeDuplicates {
    
    // Function to check if element exists in result array
    static boolean isExists(int[] result, int size, int value) {
        for(int i = 0; i < size; i++) {
            if(result[i] == value) {
                return true;
            }
        }
        return false;
    }
    
    // Function to remove duplicates
    static int removeDuplicates(int[] arr, int[] result) {
        int resultSize = 0;
        
        for(int i = 0; i < arr.length; i++) {
            if(!isExists(result, resultSize, arr[i])) {
                result[resultSize] = arr[i];
                resultSize++;
            }
        }
        
        return resultSize;
    }
    
    // Function to display array
    static void displayArray(int[] arr, int size) {
        System.out.print("Array: ");
        for(int i = 0; i < size; i++) {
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
        
        System.out.println("Original array:");
        displayArray(arr, n);
        
        int[] result = new int[n];
        int resultSize = removeDuplicates(arr, result);
        
        System.out.println("After removing duplicates:");
        displayArray(result, resultSize);
        
        sc.close();
    }
}