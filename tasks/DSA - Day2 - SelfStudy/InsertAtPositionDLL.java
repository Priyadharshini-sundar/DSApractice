import java.util.Scanner;

class InsertAtPositionDLL {
    static class Node {
        int data;
        Node next, prev;
        Node(int d) { data = d; }
    }

    static Node insert(Node head, int k, int val) {
        Node n = new Node(val);

        if (k == 0) {
            n.next = head;
            if (head != null) head.prev = n;
            return n;
        }

        Node temp = head;
        for (int i = 0; i < k - 1; i++)
            temp = temp.next;

        n.next = temp.next;
        n.prev = temp;
        if (temp.next != null) temp.next.prev = n;
        temp.next = n;

        return head;
    }

    static Node createDLL(int[] arr) {
        Node head = null, tail = null;
        for (int x : arr) {
            Node n = new Node(x);
            if (head == null) {
                head = tail = n;
            } else {
                tail.next = n;
                n.prev = tail;
                tail = n;
            }
        }
        return head;
    }

    static void display(Node head) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        System.out.print("Forward: ");
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        Node head = createDLL(arr);
        
        System.out.println("Original Doubly Linked List:");
        display(head);
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter position to insert at: ");
        int position = sc.nextInt();
        System.out.print("Enter value to insert: ");
        int value = sc.nextInt();
        
        head = insert(head, position, value);
        System.out.println("After inserting " + value + " at position " + position + ":");
        display(head);
    }
}
