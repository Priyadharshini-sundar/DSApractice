import java.util.Scanner;

public class LongestValidParentheses {
    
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
            return -1;
        }
        
        int peek() {
            if(top >= 0) {
                return stack[top];
            }
            return -1;
        }
        
        boolean isEmpty() {
            return top == -1;
        }
    }
    
    // Function to find longest valid parentheses length
    static int findLongestValidLength(String s) {
        SimpleStack stk = new SimpleStack(s.length());
        stk.push(-1);
        int maxLen = 0;
        
        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '(') {
                stk.push(i);
            } else {
                stk.pop();
                
                if(stk.isEmpty()) {
                    stk.push(i);
                } else {
                    maxLen = Math.max(maxLen, i - stk.peek());
                }
            }
        }
        
        return maxLen;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter parentheses string: ");
        String s = sc.nextLine();
        
        int longestLength = findLongestValidLength(s);
        
        System.out.println("Longest valid parentheses length: " + longestLength);
        
        sc.close();
    }
}
