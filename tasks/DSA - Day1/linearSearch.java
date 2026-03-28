import java.util.Scanner;
public class linearSearch {

    static int search(int arr[], int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;   
            }
        }
        return -1;  
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the size: ");
        int size = scan.nextInt();

        int arr[] = new int[size];

        System.out.println("Enter the elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = scan.nextInt();
        }

        System.out.print("Enter the target value: ");
        int target = scan.nextInt();

        int result = search(arr, target);

        if (result != -1)
            System.out.println(result);
        else
            System.out.println(-1);

        scan.close();
    }
}
