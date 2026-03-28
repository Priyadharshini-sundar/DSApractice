package demo;
import java.util.Scanner;
import java.util.Stack;  

public class NestingDepth {
    public static int maxDepth(String s) {
        Stack<Character> stack = new Stack<>();
        int maxDepth = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') {
                stack.push(c);             
                if (stack.size() > maxDepth) {
                    maxDepth = stack.size();
                }
            } else if (c == ')') {
                if (!stack.isEmpty()) {
                    stack.pop();           
                }
            }
        }
        return maxDepth;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the string: ");
        String s = scan.nextLine();

        System.out.println("Maximum depth: " + maxDepth(s));
        scan.close();
    }
}


