import java.util.List;
import java.util.Optional;

/**
 * SOLUTION — First even number
 *
 * findFirst() returns Optional<Integer> for free: it's the first element that
 * survived the filter, or empty if none did. No manual "found a null?" tracking.
 */
public class FirstEven {

    static Optional<Integer> firstEven(List<Integer> nums) {
        return nums.stream()
                .filter(n -> n % 2 == 0)
                .findFirst();
    }

    public static void main(String[] args) {
        System.out.println(firstEven(List.of(1, 3, 6, 8)));
        System.out.println(firstEven(List.of(1, 3, 5)));
        System.out.println("with fallback: " + firstEven(List.of(1, 3, 5)).orElse(-1));
    }
}
