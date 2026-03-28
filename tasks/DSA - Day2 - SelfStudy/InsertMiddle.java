import java.util.Scanner;

class InsertMiddle {
    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    static Node insertMiddle(Node head, int key) {
        int len = 0;
        Node temp = head;
        while (temp != null) {
            len++;
            temp = temp.next;
        }

        int mid = len / 2;
        temp = head;
        for (int i = 1; i < mid; i++)
            temp = temp.next;

        Node n = new Node(key);
        n.next = temp.next;
        temp.next = n;
        return head;
    }

    static void display(Node head) {
        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(4);

        System.out.print("Enter key: ");
        int key = sc.nextInt();

        head = insertMiddle(head, key);
        display(head);
    }
}
