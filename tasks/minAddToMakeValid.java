import java.util.Scanner;

public class minAddToMakeValid {
    
    // Function to calculate minimum additions needed
    static int calculateMinAdditions(String s) {
        int openCount = 0;      // Count of unmatched '(' 
        int addNeeded = 0;      // Count of ')' that need opening '('
        
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            
            if(ch == '(') {
                openCount++;
            } else if(ch == ')') {
                if(openCount > 0) {
                    openCount--;    // Match with previous '('
                } else {
                    addNeeded++;    // Need to add '(' for this ')'
                }
            }
        }
        
        // All remaining '(' need a closing ')'
        return addNeeded + openCount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter parentheses string: ");
        String s = sc.nextLine();
        
        int minAdditions = calculateMinAdditions(s);
        
        System.out.println("Minimum additions needed: " + minAdditions);
        
        sc.close();
    }
}
