import java.util.Scanner;

public class NextGreaterElement {
    
    // Function to find next greater element for each element
    static void findNextGreater(int[] arr1, int[] arr2) {
        System.out.println("Next Greater Elements:");
        
        for(int i = 0; i < arr1.length; i++) {
            int num = arr1[i];
            int nextGreater = -1;
            
            // Find position of current element in arr2
            int pos = -1;
            for(int j = 0; j < arr2.length; j++) {
                if(arr2[j] == num) {
                    pos = j;
                    break;
                }
            }
            
            // Find next greater element from position onwards
            if(pos != -1) {
                for(int j = pos + 1; j < arr2.length; j++) {
                    if(arr2[j] > num) {
                        nextGreater = arr2[j];
                        break;
                    }
                }
            }
            
            System.out.println(num + " -> " + nextGreater);
        }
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
        
        System.out.print("Enter size of first array: ");
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];
        System.out.println("Enter elements of first array:");
        for(int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }
        
        System.out.print("Enter size of second array: ");
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];
        System.out.println("Enter elements of second array:");
        for(int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }
        
        displayArray(arr1);
        displayArray(arr2);
        
        findNextGreater(arr1, arr2);
        
        sc.close();
    }
}
