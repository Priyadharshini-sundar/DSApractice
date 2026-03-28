package demo;
import java.util.Scanner;

public class FirstOccurence {
  
    public static int firstIndex(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int result = -1;
        
    while (low <= high) {
    	int mid = (low + high) / 2;
    	
            if (arr[mid] == target) {
                result = mid;
                high = mid - 1; } 
            else if (arr[mid] < target) {
                low = mid + 1;} 
            else {
                high = mid - 1;}}
        return result;}

    public static void main(String[] args) {
    	
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the size: ");
        int n = scan.nextInt();
        
        int[] arr = new int[n];
        
        System.out.println("Enter the elements: ");
        for (int i = 0; i < n; i++) {
        	arr[i] = scan.nextInt();
        }
        
        System.out.println("Enter the target value: ");
        int target = scan.nextInt();
        
        System.out.println("First occurrence index: " + firstIndex(arr, target));
        scan.close();
    }
}

