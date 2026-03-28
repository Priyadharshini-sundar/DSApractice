import java.util.Scanner;

public class Q4_MiddleNode {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node findMiddle(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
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

        Node middle = findMiddle(head);

        while (middle != null) {
            System.out.print(middle.data + " ");
            middle = middle.next;
        }
    }
}
