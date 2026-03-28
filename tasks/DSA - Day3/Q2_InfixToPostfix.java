import java.util.Stack;
import java.util.Scanner;

public class Q2_InfixToPostfix {

    static int precedence(char c) {
        if (c == '+' || c == '-') return 1;
        if (c == '*' || c == '/') return 2;
        if (c == '^') return 3;
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String exp = sc.next();
        Stack<Character> stack = new Stack<>();
        String result = "";

        for (char ch : exp.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                result += ch;
            } else if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                while (stack.peek() != '(')
                    result += stack.pop();
                stack.pop();
            } else {
                while (!stack.isEmpty() && precedence(ch) <= precedence(stack.peek()))
                    result += stack.pop();
                stack.push(ch);
            }
        }

        while (!stack.isEmpty())
            result += stack.pop();

        System.out.println(result);
    }
}
