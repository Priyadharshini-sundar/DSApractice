package demo;
import java.util.Scanner;

public class MisplacedElements {
   
    public static int countMisplaced(int[] heights) {
    	
        int n = heights.length;
        int[] correct = new int[n];
        
        for (int i = 0; i < n; i++) {
        	correct[i] = heights[i];}
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (correct[j] > correct[j + 1]) {
                    int temp = correct[j];
                    correct[j] = correct[j + 1];
                    correct[j + 1] = temp;
                }}}
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (heights[i] != correct[i]) {
            	count++;}}
        return count;}
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Enter the size: ");
        int n = scan.nextInt();
        
        int[] heights = new int[n];
        
        System.out.println("Enter the elements: ");
        for (int i = 0; i < n; i++) {
        	heights[i] = scan.nextInt();
        }
        
        System.out.println("Misplaced count: " + countMisplaced(heights));
        scan.close();
    }
}



