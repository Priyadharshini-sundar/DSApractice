import java.util.Scanner;

public class Q6_DeleteXth {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node delete(Node head, int x) {

        if (x == 1)
            return head.next;

        Node temp = head;

        for (int i = 1; i < x - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp != null && temp.next != null) {
            temp.next = temp.next.next;
        }

        return head;
    }

    static Node createList(int[] arr) {
        Node head = null, tail = null;
        for (int x : arr) {
            Node newNode = new Node(x);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }
        return head;
    }

    static void display(Node head) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        System.out.print("List: ");
        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        Node head = createList(arr);
        
        System.out.println("Original Linked List:");
        display(head);
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter position to delete (1-based): ");
        int x = sc.nextInt();
        
        head = delete(head, x);
        System.out.println("After deleting node at position " + x + ":");
        display(head);
    }
}
