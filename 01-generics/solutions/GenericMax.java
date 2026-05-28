import java.util.List;

/**
 * SOLUTION — Generic max()
 *
 * The bound <T extends Comparable<T>> is what makes this work: it promises
 * the compiler that every T has a compareTo method, so we're allowed to
 * call it. Without the bound, T would just be Object and compareTo wouldn't exist.
 */
public class GenericMax {

    static <T extends Comparable<T>> T max(List<T> list) {
        T best = list.get(0);
        for (T item : list) {
            if (item.compareTo(best) > 0) {   // item is bigger than current best
                best = item;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println("max ints   = " + max(List.of(3, 9, 1, 7)));
        System.out.println("max words  = " + max(List.of("pear", "apple", "kiwi")));
        System.out.println("max double = " + max(List.of(2.5, 9.9, 0.1)));
    }
}
