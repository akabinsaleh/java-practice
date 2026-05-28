import java.util.List;

/**
 * CHALLENGE 2 — Generic max()                                    [medium]
 *
 * Write a generic method that returns the largest element of a list.
 * It must work for ANY type that is Comparable (String, Integer, ...).
 *
 * Hint: use a bounded type parameter:
 *     static <T extends Comparable<T>> T max(List<T> list)
 * Compare elements with a.compareTo(b)  (returns >0 if a is bigger).
 *
 * Assume the list is non-empty.
 */
public class GenericMax {

    // TODO: change the signature to be generic and bounded by Comparable,
    //       then find and return the largest element.
    static Object max(List<?> list) {
        // TODO: implement
        return null;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        // Once your signature is generic these calls will type-check cleanly.
        System.out.println("max ints   = " + max(List.of(3, 9, 1, 7))        + "   (expected: 9)");
        System.out.println("max words  = " + max(List.of("pear", "apple", "kiwi")) + "   (expected: pear)");
        System.out.println("max double = " + max(List.of(2.5, 9.9, 0.1))     + "   (expected: 9.9)");
    }
}
