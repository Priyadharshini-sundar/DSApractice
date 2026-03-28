import java.util.Scanner;

class DeleteXCLL {
    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    static Node deleteX(Node head, int x) {
        if (x == 1) return head.next;

        Node temp = head;
        for (int i = 1; i < x - 1; i++)
            temp = temp.next;

        temp.next = temp.next.next;
        return head;
    }

    static Node createCLL(int[] arr) {
        Node head = null, tail = null;
        for (int x : arr) {
            Node n = new Node(x);
            if (head == null) {
                head = tail = n;
                tail.next = head;
            } else {
                tail.next = n;
                tail = n;
                tail.next = head;
            }
        }
        return head;
    }

    static void display(Node head) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != head);
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        Node head = createCLL(arr);
        
        System.out.println("Original Circular Linked List:");
        display(head);
        
        System.out.print("Enter position to delete: ");
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        
        head = deleteX(head, x);
        System.out.println("After deleting node at position " + x + ":");
        display(head);
    }
}
