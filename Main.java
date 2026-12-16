import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static int longestValidParentheses(String s) {
        Deque<Integer> indices = new ArrayDeque<Integer>();
        indices.push(-1);
        int longest = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                indices.push(i);
            } else {
                indices.pop();
                if (indices.isEmpty()) {
                    indices.push(i);
                } else {
                    longest = Math.max(longest, i - indices.peek());
                }
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.hasNext() ? scanner.next() : "";
        System.out.println(longestValidParentheses(input));
        scanner.close();
    }
}
