import java.util.Scanner;

public class Q8_RemoveElements {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node remove(Node head, int value) {

        while (head != null && head.data == value) {
            head = head.next;
        }

        Node temp = head;

        while (temp != null && temp.next != null) {
            if (temp.next.data == value) {
                temp.next = temp.next.next;
            } else {
                temp = temp.next;
            }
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
        int[] arr = {10, 20, 10, 30, 10, 40, 50};
        Node head = createList(arr);
        
        System.out.println("Original Linked List:");
        display(head);
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value to remove: ");
        int value = sc.nextInt();
        
        head = remove(head, value);
        System.out.println("After removing all occurrences of " + value + ":");
        display(head);
    }
}
