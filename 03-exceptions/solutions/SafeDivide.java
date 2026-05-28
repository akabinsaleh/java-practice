/**
 * SOLUTION — Safe divide
 *
 * Wrap the risky operation in try; if it throws, return the fallback.
 * This is the core pattern: "attempt something, recover with a default on failure."
 */
public class SafeDivide {

    static int divide(int a, int b, int fallback) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            return fallback;
        }
    }

    public static void main(String[] args) {
        System.out.println(divide(10, 2, -1));
        System.out.println(divide(10, 0, -1));
        System.out.println(divide(7, 3, -1));
    }
}
