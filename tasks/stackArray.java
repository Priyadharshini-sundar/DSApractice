import java.util.Scanner;

// Stack implementation using Array
class StackArray {
    private int maxSize;
    private int top;
    private int[] stack;

    // Constructor
    StackArray(int maxSize) {
        this.maxSize = maxSize;
        stack = new int[maxSize];
        top = -1;
    }

    // Function to check if stack is empty
    boolean isEmpty() {
        return (top == -1);
    }

    // Function to check if stack is full
    boolean isFull() {
        return (top == maxSize - 1);
    }

    // Function to push element onto stack
    void push(int value) {
        if (isFull()) {
            System.out.println("Stack is full");
        } else {
            stack[++top] = value;
            System.out.println("Pushed: " + value);
        }
    }

    // Function to pop element from stack
    void pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Popped: " + stack[top]);
            top--;
        }
    }

    // Function to peek at top element
    void peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Top element: " + stack[top]);
        }
    }

    // Function to display stack
    void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.print("Stack: ");
            for (int i = 0; i <= top; i++) {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        }
    }
}

public class stackArray {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Enter the stack size: ");
        int maxSize = scan.nextInt();

        StackArray stk = new StackArray(maxSize);

        while (true) {
            System.out.println("\n======== STACK MENU ========");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.println("============================");

            System.out.print("Enter your choice: ");
            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    int value = scan.nextInt();
                    stk.push(value);
                    break;

                case 2:
                    stk.pop();
                    break;

                case 3:
                    stk.peek();
                    break;

                case 4:
                    stk.display();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    scan.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}