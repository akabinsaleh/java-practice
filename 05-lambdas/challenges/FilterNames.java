import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * CHALLENGE 2 — Filter with a Predicate                          [easy]
 *
 * Implement filter(list, test): return a new list containing only the items
 * for which test.test(item) is true. (This is basically how Stream.filter works
 * under the hood — you're building it by hand to understand it.)
 *
 * Examples:
 *   filter(["ana","bob","al","mary"], s -> s.length() > 2) -> ["ana","bob","mary"]
 *   filter([1,2,3,4,5,6], n -> n % 2 == 0)                 -> [2,4,6]
 */
public class FilterNames {

    static <T> List<T> filter(List<T> items, Predicate<T> test) {
        // TODO: loop, keep items where test.test(item) is true
        return null;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        var names = List.of("ana", "bob", "al", "mary");
        System.out.println(filter(names, s -> s.length() > 2) + "   (expected: [ana, bob, mary])");

        var nums = List.of(1, 2, 3, 4, 5, 6);
        System.out.println(filter(nums, n -> n % 2 == 0) + "   (expected: [2, 4, 6])");
    }
}
