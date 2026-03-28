import java.util.Scanner;
public class bubbleSort {
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the size : ");
        int size = scan.nextInt();
        
        int arr[] = new int[size];
        System.out.println("Enter the elements: ");
        for(int i = 0; i < size; i++){
            arr[i] = scan.nextInt();
        }

        Sort(arr);

        for(int x : arr){
            System.out.print(x +" ");
        }
    }

    private static void Sort(int arr[]){
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
        if (arr[j] > arr[j + 1]) {
            int temp = arr[j];
            arr[j] = arr[j + 1];
            arr[j + 1] = temp;
            }
        }
    }   
    }
}
