import java.util.List;
import java.util.stream.Collectors;

/**
 * SOLUTION — Uppercase + sort + collect
 *
 * Read it top to bottom like a sentence: take the names, turn each upper case,
 * sort them, gather into a list. sorted() with no argument uses natural
 * (alphabetical) order. Java 16+ also lets you use .toList() instead of collect.
 */
public class NamesToUpper {

    static List<String> shout(List<String> names) {
        return names.stream()
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        System.out.println(shout(List.of("bob", "ana", "cara")));
        System.out.println(shout(List.of("Zed", "amy")));
    }
}
