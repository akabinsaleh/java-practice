import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * SOLUTION — Remove duplicates, keep order
 *
 * LinkedHashSet does both jobs at once: it rejects duplicates AND remembers
 * insertion order. So we could even just `return new ArrayList<>(new
 * LinkedHashSet<>(input));`. Here we do it explicitly to show the "have I
 * seen this?" pattern, which generalizes to many problems.
 */
public class RemoveDuplicates {

    static <T> List<T> dedupe(List<T> input) {
        Set<T> seen = new LinkedHashSet<>();
        List<T> result = new ArrayList<>();
        for (T item : input) {
            if (seen.add(item)) {     // add() returns true only if it was NEW
                result.add(item);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(dedupe(List.of(3, 1, 3, 2, 1, 4)));
        System.out.println(dedupe(List.of("x", "y", "x", "z")));
    }
}
