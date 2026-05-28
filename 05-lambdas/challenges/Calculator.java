/**
 * CHALLENGE 1 — Your own functional interface                    [easy]
 *
 * Define a functional interface IntBinaryOp with one method:
 *     int apply(int a, int b);
 *
 * Then implement compute(a, b, op): it just calls op.apply(a, b).
 * In main, pass DIFFERENT lambdas (add, multiply, max) to the SAME method.
 *
 * The lesson: behavior (the lambda) can be passed around like data.
 *
 * Examples:
 *   compute(3, 4, (a,b) -> a + b)  -> 7
 *   compute(3, 4, (a,b) -> a * b)  -> 12
 */
public class Calculator {

    // TODO: declare the functional interface
    // @FunctionalInterface interface IntBinaryOp { int apply(int a, int b); }

    static int compute(int a, int b, /* TODO: IntBinaryOp op */ Object op) {
        // TODO: call op.apply(a, b) and return it
        return 0;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        // Once IntBinaryOp exists, change the parameter type above and call like:
        // System.out.println(compute(3, 4, (a, b) -> a + b));            // 7
        // System.out.println(compute(3, 4, (a, b) -> a * b));            // 12
        // System.out.println(compute(3, 4, (a, b) -> Math.max(a, b)));   // 4
        System.out.println("Define IntBinaryOp, fix compute's parameter type, then test add/multiply/max.");
        System.out.println("Expected: 7, 12, 4");
    }
}
