import java.util.Scanner;

public class Q3_InsertAtPosition {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node insert(Node head, int value, int position) {

        Node newNode = new Node(value);

        if (position == 0) {
            newNode.next = head;
            return newNode;
        }

        Node temp = head;

        for (int i = 0; i < position - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp != null) {
            newNode.next = temp.next;
            temp.next = newNode;
        }

        return head;
    }

    static void print(Node head) {
        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node head = null, tail = null;

        while (true) {
            int value = sc.nextInt();
            if (value == -1)
                break;

            Node node = new Node(value);

            if (head == null) {
                head = tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
        }

        int val = sc.nextInt();
        int pos = sc.nextInt();

        head = insert(head, val, pos);
        print(head);
    }
}
