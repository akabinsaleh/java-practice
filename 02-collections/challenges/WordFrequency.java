import java.util.Map;

/**
 * CHALLENGE 1 — Word frequency                                    [easy]
 *
 * Given an array of words, return a Map from each word to the number of
 * times it appears.
 *
 * Example:
 *   ["a", "b", "a", "c", "a"]  ->  {a=3, b=1, c=1}
 *
 * Hint: Map's merge(key, 1, Integer::sum) or getOrDefault(key, 0) + 1.
 */
public class WordFrequency {

    static Map<String, Integer> count(String[] words) {
        // TODO: build and return the frequency map
        return null;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        var result = count(new String[]{"a", "b", "a", "c", "a"});
        System.out.println("result = " + result);
        System.out.println("expected: {a=3, b=1, c=1}  (order may differ)");
        System.out.println("count of 'a' = " + (result == null ? "null" : result.get("a")) + "   (expected: 3)");
    }
}
