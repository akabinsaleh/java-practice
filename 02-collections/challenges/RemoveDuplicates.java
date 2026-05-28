import java.util.List;

/**
 * CHALLENGE 2 — Remove duplicates, keep order                    [medium]
 *
 * Given a list, return a new list with duplicates removed, keeping the
 * FIRST occurrence of each element in its original position.
 *
 * Example:
 *   [3, 1, 3, 2, 1, 4]  ->  [3, 1, 2, 4]
 *
 * Hint: a Set tells you "have I seen this already?" in O(1).
 *       Which Set implementation also remembers insertion order?
 */
public class RemoveDuplicates {

    static <T> List<T> dedupe(List<T> input) {
        // TODO: return a new list with duplicates removed, order preserved
        return null;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        System.out.println(dedupe(List.of(3, 1, 3, 2, 1, 4)) + "   (expected: [3, 1, 2, 4])");
        System.out.println(dedupe(List.of("x", "y", "x", "z")) + "   (expected: [x, y, z])");
    }
}
