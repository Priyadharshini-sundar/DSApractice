import java.util.Scanner;

public class ScoreOfParentheses {
    
    // Custom simple stack implementation
    static class SimpleStack {
        int[] stack;
        int top;
        int maxSize;
        
        SimpleStack(int size) {
            maxSize = size;
            stack = new int[size];
            top = -1;
        }
        
        void push(int val) {
            if(top < maxSize - 1) {
                stack[++top] = val;
            }
        }
        
        int pop() {
            if(top >= 0) {
                return stack[top--];
            }
            return 0;
        }
        
        int peek() {
            if(top >= 0) {
                return stack[top];
            }
            return 0;
        }
        
        boolean isEmpty() {
            return top == -1;
        }
    }
    
    // Function to calculate score of parentheses
    static int calculateScore(String s) {
        SimpleStack stk = new SimpleStack(s.length());
        stk.push(0);
        
        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '(') {
                stk.push(0);
            } else {
                int v = stk.pop();
                int prevScore = stk.pop();
                stk.push(prevScore + Math.max(2 * v, 1));
            }
        }
        
        return stk.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter parentheses string: ");
        String s = sc.nextLine();
        
        int score = calculateScore(s);
        
        System.out.println("Score of parentheses: " + score);
        
        sc.close();
    }
}
