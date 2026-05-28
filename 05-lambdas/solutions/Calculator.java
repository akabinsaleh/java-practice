/**
 * SOLUTION — Your own functional interface
 *
 * IntBinaryOp has a single abstract method, so any matching lambda can stand in
 * for it. compute() doesn't care WHAT the operation is — it just calls apply().
 * That's "behavior as a parameter."
 */
public class Calculator {

    @FunctionalInterface
    interface IntBinaryOp {
        int apply(int a, int b);
    }

    static int compute(int a, int b, IntBinaryOp op) {
        return op.apply(a, b);
    }

    public static void main(String[] args) {
        System.out.println(compute(3, 4, (a, b) -> a + b));          // 7
        System.out.println(compute(3, 4, (a, b) -> a * b));          // 12
        System.out.println(compute(3, 4, (a, b) -> Math.max(a, b))); // 4
        System.out.println(compute(3, 4, Math::max));                // 4 (method ref)
    }
}
