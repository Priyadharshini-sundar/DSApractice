import java.util.Scanner;

public class RepeatedValues {
    
    // Function to count occurrences of element
    static int countOccurrences(int[] arr, int value) {
        int count = 0;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == value) {
                count++;
            }
        }
        return count;
    }
    
    // Function to check if element is already printed
    static boolean isPrinted(int[] printed, int size, int value) {
        for(int i = 0; i < size; i++) {
            if(printed[i] == value) {
                return true;
            }
        }
        return false;
    }
    
    // Function to find and display repeated values
    static void findRepeated(int[] arr) {
        int[] printed = new int[arr.length];
        int printedCount = 0;
        boolean found = false;
        
        System.out.print("Repeated values: ");
        
        for(int i = 0; i < arr.length; i++) {
            int count = countOccurrences(arr, arr[i]);
            
            if(count > 1 && !isPrinted(printed, printedCount, arr[i])) {
                System.out.print(arr[i] + " ");
                printed[printedCount] = arr[i];
                printedCount++;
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
        findRepeated(arr);
        
        sc.close();
    }
}
