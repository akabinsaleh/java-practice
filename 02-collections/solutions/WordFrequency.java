import java.util.HashMap;
import java.util.Map;

/**
 * SOLUTION — Word frequency
 *
 * merge(key, 1, Integer::sum) means: "if key is absent, put 1; otherwise
 * replace the old value with sum(oldValue, 1)." It's the cleanest counting idiom.
 */
public class WordFrequency {

    static Map<String, Integer> count(String[] words) {
        Map<String, Integer> freq = new HashMap<>();
        for (String w : words) {
            freq.merge(w, 1, Integer::sum);
        }
        return freq;
    }

    public static void main(String[] args) {
        var result = count(new String[]{"a", "b", "a", "c", "a"});
        System.out.println("result = " + result);
        System.out.println("count of 'a' = " + result.get("a"));
    }
}
