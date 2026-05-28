import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * SOLUTION — Group words by length
 *
 * groupingBy takes a "classifier" function that produces the key for each
 * element. Here the key is the word's length, so words land in the bucket for
 * their length. The result is a Map<Integer, List<String>> built for you.
 */
public class GroupByLength {

    static Map<Integer, List<String>> group(List<String> words) {
        return words.stream()
                .collect(Collectors.groupingBy(String::length));
    }

    public static void main(String[] args) {
        System.out.println(group(List.of("hi", "by", "yes", "no", "wow")));
    }
}
