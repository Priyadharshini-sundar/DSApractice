import java.util.Scanner;

// Node class for linked list based queue
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Queue implementation using Linked List
class Queue {
    Node front = null;
    Node rear = null;

    // Function to add element to queue
    void enqueue(int data) {
        Node newNode = new Node(data);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        System.out.println("Enqueued: " + data);
    }

    // Function to remove element from queue
    void dequeue() {
        if (front == null) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Dequeued: " + front.data);
        front = front.next;

        if (front == null) {
            rear = null;
        }
    }

    // Function to search element in queue
    void search(int value) {
        if (front == null) {
            System.out.println("Queue is empty");
            return;
        }

        Node current = front;
        int position = 1;

        while (current != null) {
            if (current.data == value) {
                System.out.println("Element found at position: " + position);
                return;
            }
            current = current.next;
            position++;
        }

        System.out.println("Element not found");
    }

    // Function to display queue
    void display() {
        if (front == null) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue: ");
        Node current = front;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}

public class queueLinkedList {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Queue q = new Queue();

        while (true) {
            System.out.println("\n======= QUEUE MENU =======");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Search");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.println("==========================");

            System.out.print("Enter your choice: ");
            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value: ");
                    q.enqueue(scan.nextInt());
                    break;

                case 2:
                    q.dequeue();
                    break;

                case 3:
                    System.out.print("Enter element to search: ");
                    q.search(scan.nextInt());
                    break;

                case 4:
                    q.display();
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
