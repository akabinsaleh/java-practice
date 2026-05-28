import java.util.Optional;

/**
 * CHALLENGE 3 — Chaining with flatMap                           [medium]
 *
 * A User MIGHT have an Address; an Address MIGHT have a city. Both are modeled
 * with Optional. Implement cityOf(user): return the user's city if every step
 * exists, otherwise "unknown" — WITHOUT any null checks or nested if-statements.
 *
 * The trick:
 *   - getAddress() returns Optional<Address>  -> use flatMap (it returns an Optional)
 *   - getCity()    returns Optional<String>   -> use flatMap again
 *   - finish with orElse("unknown")
 *
 * If you used map() on getAddress you'd get Optional<Optional<Address>> — that's
 * exactly the mess flatMap exists to prevent.
 */
public class ChainOptional {

    static class Address {
        private final String city;   // may be null
        Address(String city) { this.city = city; }
        Optional<String> getCity() { return Optional.ofNullable(city); }
    }

    static class User {
        private final Address address;   // may be null
        User(Address address) { this.address = address; }
        Optional<Address> getAddress() { return Optional.ofNullable(address); }
    }

    static String cityOf(User user) {
        // TODO: chain getAddress -> getCity with flatMap, then orElse("unknown")
        return "unknown";
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        User full    = new User(new Address("Paris"));
        User noCity   = new User(new Address(null));
        User noAddr   = new User(null);

        System.out.println(cityOf(full)   + "   (expected: Paris)");
        System.out.println(cityOf(noCity) + "   (expected: unknown)");
        System.out.println(cityOf(noAddr) + "   (expected: unknown)");
    }
}
