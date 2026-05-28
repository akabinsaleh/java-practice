import java.util.List;
import java.util.Map;

/**
 * CHALLENGE 3 — Group words by length                           [medium]
 *
 * Return a Map where the key is a word length and the value is the list of
 * words that have that length.
 *
 * Example:
 *   ["hi", "by", "yes", "no", "wow"]
 *     -> {2=[hi, by, no], 3=[yes, wow]}
 *
 * Hint: Collectors.groupingBy(String::length) does almost all the work.
 */
public class GroupByLength {

    static Map<Integer, List<String>> group(List<String> words) {
        // TODO: collect with groupingBy keyed on word length
        return null;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        var result = group(List.of("hi", "by", "yes", "no", "wow"));
        System.out.println(result);
        System.out.println("expected: {2=[hi, by, no], 3=[yes, wow]}  (order may vary)");
    }
}
