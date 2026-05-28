import java.util.HashSet;
import java.util.Set;

/**
 * SOLUTION — Contains duplicate
 *
 * set.add(x) returns false when x was already there, so the moment add fails we
 * know we've seen this value before. One pass, O(n) time, O(n) space — far
 * better than comparing every pair (O(n^2)).
 */
public class ContainsDuplicate {

    static boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int n : nums) {
            if (!seen.add(n)) {     // add failed -> n was already present
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(containsDuplicate(new int[]{1, 2, 3, 1}));
        System.out.println(containsDuplicate(new int[]{1, 2, 3, 4}));
        System.out.println(containsDuplicate(new int[]{}));
    }
}
