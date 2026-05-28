import java.util.List;

/**
 * SOLUTION — Sum of evens
 *
 * filter narrows the stream to evens, mapToInt converts to a primitive
 * IntStream (which has a sum() method), and sum() is the terminal op.
 */
public class SumEvens {

    static int sumOfEvens(List<Integer> nums) {
        return nums.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    public static void main(String[] args) {
        System.out.println(sumOfEvens(List.of(1, 2, 3, 4, 5, 6)));
        System.out.println(sumOfEvens(List.of(1, 3, 5)));
        System.out.println(sumOfEvens(List.of(10, 20, 30)));
    }
}
