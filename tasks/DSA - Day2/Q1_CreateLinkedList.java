import java.util.Scanner;

public class Q1_CreateLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node createList() {
        Scanner sc = new Scanner(System.in);
        Node head = null;
        Node tail = null;

        while (true) {
            int value = sc.nextInt();
            if (value == -1)
                break;

            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }
        return head;
    }

    static void printList(Node head) {
        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
    }

    public static void main(String[] args) {
        Node head = createList();
        printList(head);
    }
}
