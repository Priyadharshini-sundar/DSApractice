import java.util.Scanner;

public class DistinctValues {
    
    // Function to check if element is already in result array
    static boolean isExists(int[] result, int size, int value) {
        for(int i = 0; i < size; i++) {
            if(result[i] == value) {
                return true;
            }
        }
        return false;
    }
    
    // Function to find distinct values
    static void findDistinct(int[] arr) {
        int[] distinct = new int[arr.length];
        int distinctCount = 0;
        
        for(int i = 0; i < arr.length; i++) {
            if(!isExists(distinct, distinctCount, arr[i])) {
                distinct[distinctCount] = arr[i];
                distinctCount++;
            }
        }
        
        displayArray(distinct, distinctCount);
    }
    
    // Function to display array
    static void displayArray(int[] arr, int size) {
        System.out.print("Distinct values: ");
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
        
        findDistinct(arr);
        
        sc.close();
    }
}
