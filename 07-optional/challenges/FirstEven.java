import java.util.List;
import java.util.Optional;

/**
 * CHALLENGE 2 — First even number                               [medium]
 *
 * Return the FIRST even number in the list as an Optional<Integer>.
 * If there is no even number, return an empty Optional.
 *
 * Examples:
 *   [1, 3, 6, 8]  -> Optional[6]
 *   [1, 3, 5]     -> Optional.empty
 *
 * Two valid approaches — try the stream one:
 *   list.stream().filter(...).findFirst()
 * findFirst() already returns an Optional for you.
 */
public class FirstEven {

    static Optional<Integer> firstEven(List<Integer> nums) {
        // TODO: return the first even as an Optional
        return Optional.empty();
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        System.out.println(firstEven(List.of(1, 3, 6, 8)) + "   (expected: Optional[6])");
        System.out.println(firstEven(List.of(1, 3, 5))    + "   (expected: Optional.empty)");
        // orElse gives a plain value back:
        System.out.println("with fallback: " + firstEven(List.of(1, 3, 5)).orElse(-1) + "   (expected: -1)");
    }
}
