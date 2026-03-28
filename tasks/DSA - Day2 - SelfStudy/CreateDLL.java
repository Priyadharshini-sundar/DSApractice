import java.util.Scanner;

class CreateDLL {
    static class Node {
        int data;
        Node next, prev;
        Node(int d) { data = d; }
    }

    static Node createDLL() {
        Scanner sc = new Scanner(System.in);
        Node head = null, tail = null;
        System.out.println("Enter elements (-1 to stop):");

        while (true) {
            int x = sc.nextInt();
            if (x == -1) break;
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
        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
    }

    public static void main(String[] args) {
        Node head = createDLL();
        display(head);
    }
}
