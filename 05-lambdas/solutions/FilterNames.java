import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * SOLUTION — Filter with a Predicate
 *
 * test.test(item) asks the passed-in lambda "should I keep this?". Because the
 * predicate is a parameter, the SAME filter method works for any condition and
 * any element type T. This is exactly the idea behind Stream.filter.
 */
public class FilterNames {

    static <T> List<T> filter(List<T> items, Predicate<T> test) {
        List<T> result = new ArrayList<>();
        for (T item : items) {
            if (test.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        var names = List.of("ana", "bob", "al", "mary");
        System.out.println(filter(names, s -> s.length() > 2));

        var nums = List.of(1, 2, 3, 4, 5, 6);
        System.out.println(filter(nums, n -> n % 2 == 0));
    }
}
