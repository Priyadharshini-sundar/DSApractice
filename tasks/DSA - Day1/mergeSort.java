import java.util.Scanner;

public class mergeSort {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the number of times the loop should run: ");
        int times = scan.nextInt();

        for (int i = 0; i < times; i++) {
            Sort();
        }
    }

    private static void Sort() {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the size: ");
        int size = scan.nextInt();

        int[] array = new int[size];

        System.out.println("Enter the elements: ");
        for (int j = 0; j < size; j++) {
            array[j] = scan.nextInt();
        }

        mergeSort(array);

        System.out.println("Sorted array:");
        for (int x : array) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    private static void mergeSort(int[] array) {
        int length = array.length;

        if (length <= 1)
            return;

        int middle = length / 2;

        int[] leftArray = new int[middle];
        int[] rightArray = new int[length - middle];

        for (int i = 0; i < length; i++) {
            if (i < middle)
                leftArray[i] = array[i];
            else
                rightArray[i - middle] = array[i];
        }

        mergeSort(leftArray);
        mergeSort(rightArray);
        merge(leftArray, rightArray, array);
    }

    private static void merge(int[] leftArray, int[] rightArray, int[] array) {
        int leftSize = leftArray.length;
        int rightSize = rightArray.length;

        int i = 0, l = 0, r = 0;

        while (l < leftSize && r < rightSize) {
            if (leftArray[l] <= rightArray[r]) {
                array[i++] = leftArray[l++];
            } else {
                array[i++] = rightArray[r++];
            }
        }

        while (l < leftSize) {
            array[i++] = leftArray[l++];
        }

        while (r < rightSize) {
            array[i++] = rightArray[r++];
        }
    }
}
