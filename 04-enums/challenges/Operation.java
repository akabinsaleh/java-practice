/**
 * CHALLENGE 2 — Arithmetic enum                                  [medium]
 *
 * Define an enum Operation with constants PLUS, MINUS, TIMES, DIVIDE, each of
 * which can apply itself to two doubles. Use CONSTANT-SPECIFIC methods: declare
 * an abstract method and let each constant implement it.
 *
 *   public abstract double apply(double a, double b);
 *
 * Examples:
 *   Operation.PLUS.apply(6, 2)   -> 8.0
 *   Operation.DIVIDE.apply(6, 2) -> 3.0
 *
 * The goal is to AVOID a big switch — the behavior lives on each constant.
 */
public enum Operation {

    // TODO: define each constant with its own apply(), e.g.
    // PLUS { public double apply(double a, double b) { return a + b; } },
    // ...

    PLACEHOLDER { public double apply(double a, double b) { return 0; } };

    public abstract double apply(double a, double b);

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        double a = 6, b = 2;
        for (Operation op : Operation.values()) {
            System.out.println(op + ": " + op.apply(a, b));
        }
        System.out.println("Expected: PLUS=8.0, MINUS=4.0, TIMES=12.0, DIVIDE=3.0");
    }
}
