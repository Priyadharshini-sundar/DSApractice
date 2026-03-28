class LengthDLL {
    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    static int length(Node head) {
        int count = 0;
        while (head != null) {
            count++;
            head = head.next;
        }
        return count;
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);

        System.out.println("Length: " + length(head));
    }
}
