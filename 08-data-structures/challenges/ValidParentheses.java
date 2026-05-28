import java.util.ArrayDeque;
import java.util.Deque;

/**
 * CHALLENGE 2 — Valid parentheses                               [medium]
 * (LeetCode #20)
 *
 * Given a string of just the characters ( ) [ ] { }, return true if every
 * opening bracket is closed by the SAME type in the CORRECT order.
 *
 * Examples:
 *   "()"       -> true
 *   "()[]{}"   -> true
 *   "(]"       -> false
 *   "([)]"     -> false   (wrong order)
 *   "{[]}"     -> true
 *
 * Why a stack: the most recently opened bracket must be the first one closed
 * (LIFO). Push openers; on a closer, pop and check it matches. At the end the
 * stack must be empty.
 */
public class ValidParentheses {

    static boolean isValid(String s) {
        // TODO: use a Deque<Character> as a stack
        return false;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        System.out.println(isValid("()")     + "   (expected: true)");
        System.out.println(isValid("()[]{}") + "   (expected: true)");
        System.out.println(isValid("(]")     + "   (expected: false)");
        System.out.println(isValid("([)]")   + "   (expected: false)");
        System.out.println(isValid("{[]}")   + "   (expected: true)");
    }
}
