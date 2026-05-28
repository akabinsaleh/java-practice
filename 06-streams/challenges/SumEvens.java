import java.util.List;

/**
 * CHALLENGE 1 — Sum of evens (with a stream)                      [easy]
 *
 * Return the sum of the EVEN numbers in the list. Use a stream pipeline,
 * not a manual for-loop.
 *
 * Examples:
 *   [1,2,3,4,5,6] -> 12   (2+4+6)
 *   [1,3,5]       -> 0
 *
 * Hint: stream() -> filter(...) -> mapToInt(...) -> sum()
 */
public class SumEvens {

    static int sumOfEvens(List<Integer> nums) {
        // TODO: build a stream pipeline that filters evens and sums them
        return 0;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        System.out.println(sumOfEvens(List.of(1, 2, 3, 4, 5, 6)) + "   (expected: 12)");
        System.out.println(sumOfEvens(List.of(1, 3, 5))          + "   (expected: 0)");
        System.out.println(sumOfEvens(List.of(10, 20, 30))       + "   (expected: 60)");
    }
}
