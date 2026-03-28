import java.util.Scanner;

// Node class for linked list based stack
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        next = null;
    }
}

// Stack implementation using Linked List
class StackLL {
    private Node top;

    // Constructor
    StackLL() {
        this.top = null;
    }

    // Function to push element onto stack
    void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        System.out.println(data + " pushed into stack");
    }

    // Function to pop element from stack
    void pop() {
        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println(top.data + " popped from stack");
        top = top.next;
    }

    // Function to peek at top element
    void peek() {
        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Top element: " + top.data);
    }

    // Function to display stack
    void display() {
        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }
        Node current = top;
        System.out.print("Stack: ");
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
    
    // Function to check if stack is empty
    boolean isEmpty() {
        return top == null;
    }
}

public class stacklinkedlist {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        StackLL stk = new StackLL();

        while (true) {
            System.out.println("\n===== STACK MENU =====");
            System.out.println("1. Push element");
            System.out.println("2. Pop element");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.println("======================");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter data: ");
                    stk.push(sc.nextInt());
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
                    sc.close();
                    return;
                
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
