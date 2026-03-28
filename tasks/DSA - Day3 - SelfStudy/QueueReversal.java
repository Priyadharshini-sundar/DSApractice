import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

class QueueReversal {

    static Queue reverseQueue(Queue q) {
        Stack st = new Stack();

        while (!q.isEmpty())
            st.push(q.remove());

        while (!st.isEmpty())
            q.add(st.pop());

        return q;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Queue q = new LinkedList();

        int n = sc.nextInt();
        for (int i = 0; i < n; i++)
            q.add(sc.nextInt());

        q = reverseQueue(q);

        while (!q.isEmpty())
            System.out.print(q.remove() + " ");
    }
}
