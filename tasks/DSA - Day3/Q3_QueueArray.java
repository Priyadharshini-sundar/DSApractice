import java.util.Scanner;

public class Q3_QueueArray {
    static int[] queue;
    static int front = 0, rear = -1, count = 0, size;

    static void enqueue(int x) {
        if (count < size) {
            queue[++rear] = x;
            count++;
        }
    }

    static void dequeue() {
        if (count == 0)
            System.out.println(-1);
        else {
            System.out.println(queue[front++]);
            count--;
        }
    }

    static void front() {
        if (count == 0)
            System.out.println(-1);
        else
            System.out.println(queue[front]);
    }

    static void isEmpty() {
        System.out.println(count == 0 ? 1 : 0);
    }

    static void isFull() {
        System.out.println(count == size ? 1 : 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        size = sc.nextInt();
        int m = sc.nextInt();
        queue = new int[size];

        for (int i = 0; i < m; i++) {
            int op = sc.nextInt();
            if (op == 1) enqueue(sc.nextInt());
            else if (op == 2) dequeue();
            else if (op == 3) front();
            else if (op == 4) isEmpty();
            else if (op == 5) isFull();
        }
    }
}
