import java.util.HashMap;
import java.util.Map;

/**
 * CHALLENGE 1 — Two Sum                                          [medium]
 * (LeetCode #1 — the most famous interview question there is)
 *
 * Given an array and a target, return the INDICES of the two numbers that add
 * up to the target. Exactly one solution exists; you can't use the same element
 * twice. Return them as an int[]{i, j}.
 *
 * Examples:
 *   nums=[2,7,11,15], target=9  -> [0,1]   (2 + 7)
 *   nums=[3,2,4],     target=6  -> [1,2]   (2 + 4)
 *
 * Naive: try every pair (O(n^2)). Better: ONE pass with a HashMap from value
 * to its index. For each number x, the partner you need is (target - x). If
 * you've already seen that partner, you're done — otherwise record x's index
 * and keep going.
 */
public class TwoSum {

    static int[] twoSum(int[] nums, int target) {
        // TODO: one pass with a HashMap<value, index>
        return new int[]{-1, -1};
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        System.out.println(fmt(twoSum(new int[]{2, 7, 11, 15}, 9)) + "   (expected: [0, 1])");
        System.out.println(fmt(twoSum(new int[]{3, 2, 4}, 6))      + "   (expected: [1, 2])");
        System.out.println(fmt(twoSum(new int[]{3, 3}, 6))         + "   (expected: [0, 1])");
    }

    static String fmt(int[] a) { return "[" + a[0] + ", " + a[1] + "]"; }
}
