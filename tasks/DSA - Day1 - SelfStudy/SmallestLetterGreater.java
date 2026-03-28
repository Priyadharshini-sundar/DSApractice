import java.util.*;

public class SmallestLetterGreater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of letters array: ");
        int n = sc.nextInt();

        char[] letters = new char[n];
        System.out.println("Enter letters in sorted order:");
        for (int i = 0; i < n; i++) {
            letters[i] = sc.next().charAt(0);
        }

        System.out.print("Enter target character: ");
        char target = sc.next().charAt(0);

        char result = nextGreatestLetter(letters, target);
        System.out.println("Smallest letter greater than target: " + result);
    }

    static char nextGreatestLetter(char[] letters, char target) {
        for (char ch : letters) {
            if (ch > target) return ch;
        }
        return letters[0]; // wrap around
    }
}
