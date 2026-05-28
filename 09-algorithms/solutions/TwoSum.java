import java.util.HashMap;
import java.util.Map;

/**
 * SOLUTION — Two Sum
 *
 * As we scan, `seen` maps each value we've passed to its index. For the current
 * number x, the partner we need is target - x. If that partner is already in the
 * map, we have both indices immediately. Otherwise we record x and move on.
 * One pass, O(n). The key insight: trade memory (the map) for speed.
 */
public class TwoSum {

    static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();  // value -> index
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) {
                return new int[]{seen.get(need), i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{-1, -1};  // problem guarantees this won't happen
    }

    public static void main(String[] args) {
        System.out.println(fmt(twoSum(new int[]{2, 7, 11, 15}, 9)));
        System.out.println(fmt(twoSum(new int[]{3, 2, 4}, 6)));
        System.out.println(fmt(twoSum(new int[]{3, 3}, 6)));
    }

    static String fmt(int[] a) { return "[" + a[0] + ", " + a[1] + "]"; }
}
