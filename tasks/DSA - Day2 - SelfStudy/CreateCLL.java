import java.util.Scanner;

class CreateCLL {
    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    static Node createCLL() {
        Scanner sc = new Scanner(System.in);
        Node head = null, tail = null;
        System.out.println("Enter elements (-1 to stop):");

        while (true) {
            int x = sc.nextInt();
            if (x == -1) break;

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

    public static void main(String[] args) {
        Node head = createCLL();
        Node temp = head;
        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != head);
    }
}
