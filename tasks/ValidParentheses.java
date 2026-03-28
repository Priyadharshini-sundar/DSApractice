import java.util.Scanner;

public class ValidParentheses {
    
    // Custom simple stack implementation
    static class SimpleStack {
        char[] stack;
        int top;
        int maxSize;
        
        SimpleStack(int size) {
            maxSize = size;
            stack = new char[size];
            top = -1;
        }
        
        void push(char ch) {
            if(top < maxSize - 1) {
                stack[++top] = ch;
            }
        }
        
        char pop() {
            if(top >= 0) {
                return stack[top--];
            }
            return ' ';
        }
        
        boolean isEmpty() {
            return top == -1;
        }
    }
    
    // Function to check if parentheses are valid
    static boolean isValid(String s) {
        SimpleStack stk = new SimpleStack(s.length());
        
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            
            if(ch == '(' || ch == '{' || ch == '[') {
                stk.push(ch);
            } else if(ch == ')' || ch == '}' || ch == ']') {
                if(stk.isEmpty()) {
                    return false;
                }
                
                char top = stk.pop();
                
                if((ch == ')' && top != '(') || 
                   (ch == '}' && top != '{') || 
                   (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }
        
        return stk.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter expression: ");
        String s = sc.nextLine();
        
        if(isValid(s)) {
            System.out.println("Valid parentheses expression!");
        } else {
            System.out.println("Invalid parentheses expression!");
        }
        
        sc.close();
    }
}
