import java.util.Scanner;
import java.util.Stack;

public class Q7_PostfixToPrefix {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String postfix = sc.next();
        Stack<String> stack = new Stack<>();

        for (char ch : postfix.toCharArray()) {
            if (Character.isLetter(ch)) {
                stack.push(ch + "");
            } 
            else {
                String op2 = stack.pop();
                String op1 = stack.pop();
                String exp = ch + op1 + op2;
                stack.push(exp);
            }
        }

        System.out.println(stack.pop());
    }
}
