class LengthCLL {
    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    static int length(Node head) {
        if (head == null) return 0;
        int count = 1;
        Node temp = head.next;
        while (temp != head) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = head;

        System.out.println(length(head));
    }
}
