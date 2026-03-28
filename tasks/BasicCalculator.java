import java.util.Scanner;

public class BasicCalculator {
    
    // Function to add two numbers
    static int add(int a, int b) {
        return a + b;
    }
    
    // Function to subtract two numbers
    static int subtract(int a, int b) {
        return a - b;
    }
    
    // Function to multiply two numbers
    static int multiply(int a, int b) {
        return a * b;
    }
    
    // Function to divide two numbers
    static int divide(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Division by zero");
            return 0;
        }
        return a / b;
    }
    
    // Function to perform calculation based on operator
    static int calculate(int num1, int num2, char operator) {
        switch(operator) {
            case '+':
                return add(num1, num2);
            case '-':
                return subtract(num1, num2);
            case '*':
                return multiply(num1, num2);
            case '/':
                return divide(num1, num2);
            default:
                System.out.println("Invalid operator");
                return 0;
        }
    }
    
    // Function to display menu
    static void displayMenu() {
        System.out.println("\n===== CALCULATOR MENU =====");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Exit");
        System.out.println("===========================");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        while(true) {
            displayMenu();
            System.out.print("Enter your choice (1-5): ");
            int choice = sc.nextInt();
            
            if(choice == 5) {
                System.out.println("Thank you for using Calculator!");
                break;
            }
            
            if(choice < 1 || choice > 5) {
                System.out.println("Invalid choice! Please try again.");
                continue;
            }
            
            System.out.print("Enter first number: ");
            int num1 = sc.nextInt();
            
            System.out.print("Enter second number: ");
            int num2 = sc.nextInt();
            
            char[] operators = {' ', '+', '-', '*', '/'};
            int result = calculate(num1, num2, operators[choice]);
            
            System.out.println("Result: " + result);
        }
        
        sc.close();
    }
}
