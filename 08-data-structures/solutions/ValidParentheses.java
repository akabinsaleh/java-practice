import java.util.ArrayDeque;
import java.util.Deque;

/**
 * SOLUTION — Valid parentheses
 *
 * Push every opener. When we hit a closer, the correct match MUST be on top of
 * the stack (because the last opener is the first that should close). If the
 * stack is empty or the top doesn't match, it's invalid. A leftover non-empty
 * stack at the end means some openers were never closed.
 */
public class ValidParentheses {

    static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '(' , '[' , '{' -> stack.push(c);
                case ')' -> { if (stack.isEmpty() || stack.pop() != '(') return false; }
                case ']' -> { if (stack.isEmpty() || stack.pop() != '[') return false; }
                case '}' -> { if (stack.isEmpty() || stack.pop() != '{') return false; }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("()"));
        System.out.println(isValid("()[]{}"));
        System.out.println(isValid("(]"));
        System.out.println(isValid("([)]"));
        System.out.println(isValid("{[]}"));
    }
}
