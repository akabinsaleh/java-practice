import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Runnable demo of streams: filter/map/reduce/collect, sorted, distinct,
 * groupingBy, and a primitive IntStream.
 *
 * Run:
 *   javac Example.java
 *   java Example
 */
public class Example {

    public static void main(String[] args) {
        List<Integer> nums = List.of(5, 2, 8, 2, 9, 1, 5, 4);

        // filter + mapToInt + sum
        int sumOfEvens = nums.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("sum of evens = " + sumOfEvens);   // 2+8+2+4 = 16

        // sorted + distinct + collect
        List<Integer> sortedUnique = nums.stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("sorted unique = " + sortedUnique);

        // map + collect to a joined string
        List<String> words = List.of("apple", "fig", "banana", "kiwi");
        String upper = words.stream()
                .map(String::toUpperCase)
                .collect(Collectors.joining(", "));
        System.out.println("upper joined = " + upper);

        // reduce: fold into one value
        int product = IntStream.rangeClosed(1, 5).reduce(1, (a, b) -> a * b);
        System.out.println("5! = " + product);   // 120

        // groupingBy: bucket words by length
        Map<Integer, List<String>> byLength = words.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println("grouped by length = " + byLength);

        // anyMatch / count
        System.out.println("any word longer than 5? " + words.stream().anyMatch(w -> w.length() > 5));
        System.out.println("count starting with vowel = " +
                words.stream().filter(w -> "aeiou".indexOf(w.charAt(0)) >= 0).count());
    }
}
