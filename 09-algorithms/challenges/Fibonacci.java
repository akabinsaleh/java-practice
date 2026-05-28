import java.util.HashMap;
import java.util.Map;

/**
 * CHALLENGE 4 — Fibonacci, naive then memoized                  [medium]
 *
 * The sequence: fib(0)=0, fib(1)=1, fib(n)=fib(n-1)+fib(n-2).
 *   0, 1, 1, 2, 3, 5, 8, 13, 21, ...
 *
 * Part A — fibSlow(n): write the plain recursion. It's correct but SLOW: it
 *          recomputes the same subproblems exponentially. Try fibSlow(40) and
 *          notice the pause.
 *
 * Part B — fibFast(n): same recursion, but cache each computed result in a Map
 *          (memoization). Before computing fib(n), check the cache; after
 *          computing it, store it. This makes it O(n) and fibFast(50) instant.
 *
 * fib(10) -> 55,  fib(20) -> 6765.
 */
public class Fibonacci {

    static long fibSlow(int n) {
        // TODO: base cases (0 and 1), then fibSlow(n-1) + fibSlow(n-2)
        return 0;
    }

    static long fibFast(int n) {
        // TODO: same idea, but use a Map<Integer, Long> cache to avoid repeats
        return fibFast(n, new HashMap<>());
    }

    static long fibFast(int n, Map<Integer, Long> cache) {
        // TODO: check cache, compute if missing, store, return
        return 0;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        System.out.println(fibSlow(10) + "   (expected: 55)");
        System.out.println(fibFast(20) + "   (expected: 6765)");
        System.out.println(fibFast(50) + "   (expected: 12586269025)");
    }
}
