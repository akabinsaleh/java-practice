import java.util.HashSet;
import java.util.Set;

/**
 * CHALLENGE 1 — Contains duplicate                                [easy]
 * (LeetCode #217)
 *
 * Return true if ANY value appears at least twice in the array, false if every
 * element is distinct.
 *
 * Examples:
 *   [1,2,3,1] -> true
 *   [1,2,3,4] -> false
 *
 * The naive way compares every pair (O(n^2)). Do it in ONE pass with a HashSet:
 * walk the array, and if a value is already in the set, you found a duplicate.
 * Remember: set.add(x) returns false if x was already present.
 */
public class ContainsDuplicate {

    static boolean containsDuplicate(int[] nums) {
        // TODO: one pass with a HashSet
        return false;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        System.out.println(containsDuplicate(new int[]{1, 2, 3, 1}) + "   (expected: true)");
        System.out.println(containsDuplicate(new int[]{1, 2, 3, 4}) + "   (expected: false)");
        System.out.println(containsDuplicate(new int[]{})           + "   (expected: false)");
    }
}
