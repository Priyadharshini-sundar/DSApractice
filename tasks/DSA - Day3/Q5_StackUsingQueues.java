import java.util.Queue;
import java.util.LinkedList;

public class Q5_StackUsingQueues {

    static Queue<Integer> q1 = new LinkedList<>();
    static Queue<Integer> q2 = new LinkedList<>();

    static void push(int x) {
        q2.add(x);
        while (!q1.isEmpty()) {
            q2.add(q1.remove());
        }
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    static int pop() {
        if (q1.isEmpty())
            return -1;
        return q1.remove();
    }

    public static void main(String[] args) {
        push(2);
        push(3);
        System.out.println(pop());
        push(4);
        System.out.println(pop());
    }
}
