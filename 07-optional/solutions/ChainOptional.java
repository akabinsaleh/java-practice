import java.util.Optional;

/**
 * SOLUTION — Chaining with flatMap
 *
 * Each flatMap unwraps one Optional layer. If ANY step is empty, the whole
 * chain short-circuits to empty and orElse kicks in — no null checks anywhere.
 * Compare this to the nested if (user != null && user.address != null && ...)
 * you'd otherwise write.
 */
public class ChainOptional {

    static class Address {
        private final String city;
        Address(String city) { this.city = city; }
        Optional<String> getCity() { return Optional.ofNullable(city); }
    }

    static class User {
        private final Address address;
        User(Address address) { this.address = address; }
        Optional<Address> getAddress() { return Optional.ofNullable(address); }
    }

    static String cityOf(User user) {
        return user.getAddress()      // Optional<Address>
                .flatMap(Address::getCity)   // Optional<String>
                .orElse("unknown");
    }

    public static void main(String[] args) {
        User full   = new User(new Address("Paris"));
        User noCity = new User(new Address(null));
        User noAddr = new User(null);

        System.out.println(cityOf(full));
        System.out.println(cityOf(noCity));
        System.out.println(cityOf(noAddr));
    }
}
