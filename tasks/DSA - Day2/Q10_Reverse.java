public class Q10_Reverse {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node reverse(Node head) {

        Node prev = null;
        Node current = head;

        while (current != null) {
            Node nextNode = current.next;
            current.next = prev;
            prev = current;
            current = nextNode;
        }

        return prev;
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
        
        head = reverse(head);
        System.out.println("After reversing:");
        display(head);
    }
}
