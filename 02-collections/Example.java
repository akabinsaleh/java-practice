import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * Runnable demo of List, Set, and Map.
 *
 * Run:
 *   javac Example.java
 *   java Example
 */
public class Example {

    public static void main(String[] args) {
        // ---- List ----------------------------------------------------------
        List<String> names = new ArrayList<>();
        names.add("ana");
        names.add("bob");
        names.add("cara");
        names.set(1, "bea");          // replace index 1
        names.remove("ana");          // remove by value
        System.out.println("List: " + names + ", size=" + names.size());
        System.out.println("index 0: " + names.get(0));

        // ---- Set: uniqueness -----------------------------------------------
        Set<String> seen = new HashSet<>();
        for (String word : List.of("a", "b", "a", "c", "b", "a")) {
            seen.add(word);           // duplicates silently ignored
        }
        System.out.println("HashSet (no order): " + seen);

        Set<Integer> sorted = new TreeSet<>(List.of(5, 1, 4, 1, 3, 2));
        System.out.println("TreeSet (sorted, unique): " + sorted);

        // ---- Map: counting -------------------------------------------------
        Map<String, Integer> counts = new HashMap<>();
        for (String word : "the cat sat on the mat the end".split(" ")) {
            counts.merge(word, 1, Integer::sum);   // +1, or start at 1
        }
        System.out.println("Word counts: " + counts);
        System.out.println("'the' appears " + counts.get("the") + " times");
        System.out.println("'dog' appears " + counts.getOrDefault("dog", 0) + " times");
    }
}
