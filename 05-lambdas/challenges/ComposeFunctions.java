import java.util.function.Function;

/**
 * CHALLENGE 3 — Compose functions                               [medium]
 *
 * Given two Functions f and g, build a pipeline.
 *
 * Part A: pipeline(f, g) returns a Function that applies f FIRST, then g.
 *         (i.e. g(f(x)) — same as f.andThen(g))
 *
 * Part B: in main, build trim -> toUpperCase using your pipeline and apply it
 *         to "  hello  " to get "HELLO".
 *
 * You may either implement pipeline yourself with a lambda, or return
 * f.andThen(g). Try doing it BOTH ways to see they're equivalent.
 */
public class ComposeFunctions {

    static <A, B, C> Function<A, C> pipeline(Function<A, B> f, Function<B, C> g) {
        // TODO: return a function that does g(f(x))
        return null;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        Function<Integer, Integer> doubleIt = x -> x * 2;
        Function<Integer, Integer> plusOne  = x -> x + 1;
        var p = pipeline(doubleIt, plusOne);
        System.out.println(p == null ? "null" : p.apply(5)); // expected: 11  ((5*2)+1)

        Function<String, String> trim = String::trim;
        Function<String, String> upper = String::toUpperCase;
        var clean = pipeline(trim, upper);
        System.out.println(clean == null ? "null" : "[" + clean.apply("  hello  ") + "]"); // expected: [HELLO]
    }
}
