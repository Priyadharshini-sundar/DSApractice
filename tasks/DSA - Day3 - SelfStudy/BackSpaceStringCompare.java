import java.util.Scanner;

class BackSpaceStringCompare {

    static String process(String s) {
        char[] stack = new char[s.length()];
        int top = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '#') {
                if (top != -1)
                    top--;        
            } else {
                stack[++top] = ch; 
            }
        }

        return new String(stack, 0, top + 1);
    }

    static boolean compare(String s, String t) {
        return process(s).equals(process(t));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        String t = sc.next();

        System.out.println(compare(s, t));
    }
}
