import java.util.Scanner;

// Queue implementation using Array
class QueueArray {
    int front = -1; 
    int rear = -1;
    int capacity;
    int[] arr;

    // Constructor
    QueueArray(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
    }

    // Function to check if queue is empty
    boolean isEmpty() {
        return front == -1 && rear == -1;
    }

    // Function to check if queue is full
    boolean isFull() {
        return rear == capacity - 1;
    }

    // Function to add element to queue
    void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }
        if (isEmpty())
            front = 0;

        arr[++rear] = value;
        System.out.println("Enqueued: " + value);
    }

    // Function to remove element from queue
    void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Dequeued: " + arr[front]);
        front++;

        if (front > rear) {
            front = -1;
            rear = -1;
        }
    }
    
    // Function to search element in queue
    void search(int value) {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        boolean found = false;

        for (int i = front; i <= rear; i++) {
            if (arr[i] == value) {
                System.out.println("Element " + value + " found at position: " + (i - front));
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Element " + value + " not found");
        }
    }

    // Function to display queue
    void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++)
            System.out.print(arr[i] + " ");
        System.out.println();
    }
}

public class queueArray {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the capacity: ");
        int capacity = scan.nextInt();

        QueueArray q = new QueueArray(capacity);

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
