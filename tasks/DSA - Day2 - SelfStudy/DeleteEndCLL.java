
class DeleteEndCLL {
    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    static Node deleteEnd(Node head) {
        if (head == null || head.next == head)
            return null;

        Node temp = head;
        while (temp.next.next != head)
            temp = temp.next;

        temp.next = head;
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
        
        head = deleteEnd(head);
        System.out.println("After deleting last node:");
        display(head);
    }
}
