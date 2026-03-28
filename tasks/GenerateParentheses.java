import java.util.Scanner;

public class GenerateParentheses {
    
    // Function to generate parentheses with proper balance
    static void generateParenthesis(int n, int open, int close, String current, int count) {
        // Base case: if we have used all parentheses
        if(open == n && close == n) {
            System.out.println(current);
            return;
        }
        
        // Add opening parenthesis if we haven't used all
        if(open < n) {
            generateParenthesis(n, open + 1, close, current + "(", count);
        }
        
        // Add closing parenthesis if it's valid (more closing than opening leads to invalid)
        if(close < open) {
            generateParenthesis(n, open, close + 1, current + ")", count);
        }
    }
    
    // Function to display all valid parentheses
    static void displayParentheses(int n) {
        System.out.println("Valid parentheses combinations for n = " + n + ":");
        generateParenthesis(n, 0, 0, "", 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of pairs (n): ");
        int n = sc.nextInt();
        
        if(n <= 0) {
            System.out.println("Please enter a positive number");
        } else {
            displayParentheses(n);
        }
        
        sc.close();
    }
}
