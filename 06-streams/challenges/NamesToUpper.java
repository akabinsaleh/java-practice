import java.util.List;

/**
 * CHALLENGE 2 — Uppercase + sort + collect                       [easy]
 *
 * Return a new list where every name is UPPERCASED and the result is sorted
 * alphabetically. Use a stream.
 *
 * Example:
 *   ["bob", "ana", "cara"] -> ["ANA", "BOB", "CARA"]
 *
 * Hint: stream() -> map(String::toUpperCase) -> sorted() -> collect(toList())
 */
public class NamesToUpper {

    static List<String> shout(List<String> names) {
        // TODO: map to upper case, sort, collect to a List
        return null;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        System.out.println(shout(List.of("bob", "ana", "cara")) + "   (expected: [ANA, BOB, CARA])");
        System.out.println(shout(List.of("Zed", "amy"))         + "   (expected: [AMY, ZED])");
    }
}
