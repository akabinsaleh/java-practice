import java.util.HashMap;
import java.util.Map;

/**
 * SOLUTION — Fibonacci, naive then memoized
 *
 * fibSlow recomputes the same subproblems again and again: fib(40) makes over a
 * billion calls. fibFast stores each answer the first time it's computed, so
 * every fib(k) is calculated once — turning exponential work into linear.
 * That cache-the-subproblem idea IS dynamic programming.
 */
public class Fibonacci {

    static long fibSlow(int n) {
        if (n < 2) return n;                       // fib(0)=0, fib(1)=1
        return fibSlow(n - 1) + fibSlow(n - 2);
    }

    static long fibFast(int n) {
        return fibFast(n, new HashMap<>());
    }

    static long fibFast(int n, Map<Integer, Long> cache) {
        if (n < 2) return n;
        if (cache.containsKey(n)) return cache.get(n);   // already solved
        long result = fibFast(n - 1, cache) + fibFast(n - 2, cache);
        cache.put(n, result);                            // remember it
        return result;
    }

    public static void main(String[] args) {
        System.out.println(fibSlow(10));
        System.out.println(fibFast(20));
        System.out.println(fibFast(50));
    }
}
