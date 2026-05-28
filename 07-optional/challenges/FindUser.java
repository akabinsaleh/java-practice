import java.util.Map;
import java.util.Optional;

/**
 * CHALLENGE 1 — Return an Optional from a lookup                  [easy]
 *
 * USERS maps an id to a name. Implement findName(id):
 *   - if the id exists, return an Optional containing the name
 *   - if not, return an empty Optional
 * Do NOT return null.
 *
 * Then implement greet(id): return "Hello, <name>!" if found, otherwise
 * "Hello, stranger!". Use orElse on the Optional — no if/else needed.
 *
 * Hint: Optional.ofNullable(map.get(id)) turns a possibly-null lookup into an Optional.
 */
public class FindUser {

    static final Map<Integer, String> USERS = Map.of(1, "Ana", 2, "Bob");

    static Optional<String> findName(int id) {
        // TODO: return an Optional for the name at this id
        return Optional.empty();
    }

    static String greet(int id) {
        // TODO: use findName(id) and orElse to build the greeting
        return "";
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        System.out.println(findName(1) + "   (expected: Optional[Ana])");
        System.out.println(findName(9) + "   (expected: Optional.empty)");
        System.out.println(greet(2)    + "   (expected: Hello, Bob!)");
        System.out.println(greet(9)    + "   (expected: Hello, stranger!)");
    }
}
