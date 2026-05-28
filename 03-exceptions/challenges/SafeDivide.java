/**
 * CHALLENGE 1 — Safe divide                                       [easy]
 *
 * Implement divide(a, b) that returns a / b, BUT if b is zero, catch the
 * ArithmeticException and return the given fallback value instead of crashing.
 *
 * Examples:
 *   divide(10, 2, -1)  -> 5
 *   divide(10, 0, -1)  -> -1   (division failed, fallback returned)
 *
 * The whole point: the program must NOT crash on divide-by-zero.
 */
public class SafeDivide {

    static int divide(int a, int b, int fallback) {
        // TODO: try the division; on ArithmeticException, return fallback
        return 0;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        System.out.println(divide(10, 2, -1) + "   (expected: 5)");
        System.out.println(divide(10, 0, -1) + "   (expected: -1)");
        System.out.println(divide(7, 3, -1)  + "   (expected: 2)");
    }
}
