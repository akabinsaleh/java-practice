/**
 * SOLUTION — Binary search
 *
 * Each iteration throws away half the remaining range, so it finishes in
 * O(log n). The careful bits: the loop runs while lo <= hi (so a single
 * remaining element is still checked), and we move PAST mid (mid + 1 / mid - 1)
 * to guarantee the window shrinks and we never loop forever.
 */
public class BinarySearch {

    static int search(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                lo = mid + 1;   // discard left half, target is bigger
            } else {
                hi = mid - 1;   // discard right half, target is smaller
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {-1, 0, 3, 5, 9, 12};
        System.out.println(search(nums, 9));
        System.out.println(search(nums, 2));
        System.out.println(search(nums, -1));
        System.out.println(search(nums, 12));
    }
}
