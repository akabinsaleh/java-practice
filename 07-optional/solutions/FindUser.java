import java.util.Map;
import java.util.Optional;

/**
 * SOLUTION — Return an Optional from a lookup
 *
 * ofNullable converts the possibly-null map.get() into a proper Optional.
 * greet() then leans on map + orElse so there's no explicit if/else: if the
 * name is present we format it, otherwise orElse supplies the stranger greeting.
 */
public class FindUser {

    static final Map<Integer, String> USERS = Map.of(1, "Ana", 2, "Bob");

    static Optional<String> findName(int id) {
        return Optional.ofNullable(USERS.get(id));
    }

    static String greet(int id) {
        return findName(id)
                .map(name -> "Hello, " + name + "!")
                .orElse("Hello, stranger!");
    }

    public static void main(String[] args) {
        System.out.println(findName(1));
        System.out.println(findName(9));
        System.out.println(greet(2));
        System.out.println(greet(9));
    }
}
