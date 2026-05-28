import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Runnable demo of Optional: creation, orElse, ifPresent, map, filter, flatMap.
 *
 * Run:
 *   javac Example.java
 *   java Example
 */
public class Example {

    static final Map<String, String> PHONE_BOOK = Map.of(
            "ana", "555-0001",
            "bob", "555-0002");

    // A lookup that may or may not find something: return Optional, never null.
    static Optional<String> lookup(String name) {
        return Optional.ofNullable(PHONE_BOOK.get(name));
    }

    public static void main(String[] args) {
        // present vs empty
        System.out.println("ana -> " + lookup("ana"));   // Optional[555-0001]
        System.out.println("zzz -> " + lookup("zzz"));   // Optional.empty

        // orElse: supply a fallback
        System.out.println("zzz number: " + lookup("zzz").orElse("(unknown)"));

        // ifPresent: act only when there's a value
        lookup("bob").ifPresent(num -> System.out.println("calling bob at " + num));

        // map: transform the value if present
        Optional<Integer> len = lookup("ana").map(String::length);
        System.out.println("length of ana's number = " + len.orElse(-1));

        // filter: keep only if it passes a test
        Optional<String> longNumber = lookup("ana").filter(n -> n.length() > 100);
        System.out.println("ana number longer than 100 chars? " + longNumber.isPresent());

        // orElseThrow
        try {
            lookup("nobody").orElseThrow(() -> new IllegalStateException("no such contact"));
        } catch (IllegalStateException e) {
            System.out.println("threw: " + e.getMessage());
        }

        // chaining a couple of steps
        String result = lookup("ana")
                .map(n -> n.replace("-", ""))
                .filter(n -> n.length() == 7)
                .orElse("invalid");
        System.out.println("cleaned ana number = " + result);
    }
}
