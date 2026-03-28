import java.util.Scanner;
public class missingNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the size: ");
        int size = scan.nextInt();

        int arr[] = new int [size];
        int arrSum = 0;
        System.out.println("Enter the elements: ");
        for(int i = 0; i < size; i++){
            arr[i] = scan.nextInt();
            arrSum += arr[i];
        }

        int sum = (size * (size + 1))/2;

        int missingNum = sum - arrSum;
        System.out.println(missingNum);
    }
}
