import java.util.Scanner;

public class Q1_StackArray {
    static int[] stack;
    static int top = -1;
    static int size;

    static void push(int x) {
        if (top < size - 1)
            stack[++top] = x;
    }

    static void pop() {
        if (top == -1)
            System.out.println(-1);
        else
            System.out.println(stack[top--]);
    }

    static void peek() {
        if (top == -1)
            System.out.println(-1);
        else
            System.out.println(stack[top]);
    }

    static void isEmpty() {
        System.out.println(top == -1 ? 1 : 0);
    }

    static void isFull() {
        System.out.println(top == size - 1 ? 1 : 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        size = sc.nextInt();
        int m = sc.nextInt();
        stack = new int[size];

        for (int i = 0; i < m; i++) {
            int op = sc.nextInt();
            if (op == 1) push(sc.nextInt());
            else if (op == 2) pop();
            else if (op == 3) peek();
            else if (op == 4) isEmpty();
            else if (op == 5) isFull();
        }
    }
}
