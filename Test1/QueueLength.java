package demo;
import java.util.Scanner;

class Stack {
    int[] arr;
    int top;

    Stack(int capacity) {
        arr = new int[capacity];
        top = -1;
    }

    void push(int value) {
        arr[++top] = value;
    }

    int size() {
        return top + 1;
    }
}

public class QueueLength {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Stack st = new Stack(100);

        System.out.println("Enter elements (enter char to stop):");
        while (scan.hasNextInt()) {
            st.push(scan.nextInt());
        }

        System.out.println("Queue length: " + st.size());
        scan.close();
    }
}



