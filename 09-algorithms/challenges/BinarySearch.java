/**
 * CHALLENGE 2 — Binary search                                    [easy]
 * (LeetCode #704)
 *
 * Given a SORTED (ascending) array and a target, return the index of the
 * target, or -1 if it isn't there. Must run in O(log n) — so no linear scan.
 *
 * Examples:
 *   nums=[-1,0,3,5,9,12], target=9  -> 4
 *   nums=[-1,0,3,5,9,12], target=2  -> -1
 *
 * Maintain a [lo, hi] window. Look at the middle:
 *   - equal to target? return mid.
 *   - middle too small? the answer is to the right -> lo = mid + 1.
 *   - middle too big?   the answer is to the left  -> hi = mid - 1.
 * Loop while lo <= hi. Use mid = lo + (hi - lo) / 2 to avoid overflow.
 */
public class BinarySearch {

    static int search(int[] nums, int target) {
        // TODO: implement the lo/hi/mid loop
        return -1;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        int[] nums = {-1, 0, 3, 5, 9, 12};
        System.out.println(search(nums, 9)  + "   (expected: 4)");
        System.out.println(search(nums, 2)  + "   (expected: -1)");
        System.out.println(search(nums, -1) + "   (expected: 0)");
        System.out.println(search(nums, 12) + "   (expected: 5)");
    }
}
