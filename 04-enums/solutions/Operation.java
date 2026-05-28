/**
 * SOLUTION — Arithmetic enum
 *
 * Each constant supplies its own apply() in a "constant body" { ... }.
 * The abstract method forces every constant to define behavior, and the
 * compiler will complain if you add a new constant without one. No switch needed.
 */
public enum Operation {

    PLUS   { public double apply(double a, double b) { return a + b; } },
    MINUS  { public double apply(double a, double b) { return a - b; } },
    TIMES  { public double apply(double a, double b) { return a * b; } },
    DIVIDE { public double apply(double a, double b) { return a / b; } };

    public abstract double apply(double a, double b);

    public static void main(String[] args) {
        double a = 6, b = 2;
        for (Operation op : Operation.values()) {
            System.out.println(op + ": " + op.apply(a, b));
        }
    }
}
