import java.util.function.Function;

/**
 * SOLUTION — Compose functions
 *
 * Two equivalent ways to apply f then g:
 *   1. a lambda: x -> g.apply(f.apply(x))
 *   2. the built-in: f.andThen(g)
 * Both produce a brand-new Function you can store and reuse.
 */
public class ComposeFunctions {

    static <A, B, C> Function<A, C> pipeline(Function<A, B> f, Function<B, C> g) {
        // Option 1 (explicit):
        return x -> g.apply(f.apply(x));
        // Option 2 (built-in, identical behavior):
        // return f.andThen(g);
    }

    public static void main(String[] args) {
        Function<Integer, Integer> doubleIt = x -> x * 2;
        Function<Integer, Integer> plusOne  = x -> x + 1;
        System.out.println(pipeline(doubleIt, plusOne).apply(5)); // 11

        Function<String, String> trim = String::trim;
        Function<String, String> upper = String::toUpperCase;
        System.out.println("[" + pipeline(trim, upper).apply("  hello  ") + "]"); // [HELLO]
    }
}
