import java.util.Arrays;

/**
 * Runnable demo of the core algorithm techniques: two pointers, binary search,
 * recursion, and sorting.
 *
 * Run:
 *   javac Example.java
 *   java Example
 */
public class Example {

    // Two pointers: reverse an array in place.
    static void reverseInPlace(int[] a) {
        int lo = 0, hi = a.length - 1;
        while (lo < hi) {
            int tmp = a[lo];
            a[lo] = a[hi];
            a[hi] = tmp;
            lo++;
            hi--;
        }
    }

    // Binary search on a sorted array.
    static int binarySearch(int[] a, int target) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == target) return mid;
            if (a[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    // Recursion: factorial.
    static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        reverseInPlace(a);
        System.out.println("reversed = " + Arrays.toString(a));   // [5, 4, 3, 2, 1]

        int[] sorted = {2, 5, 8, 12, 16, 23, 38};
        System.out.println("index of 16 = " + binarySearch(sorted, 16));  // 4
        System.out.println("index of 17 = " + binarySearch(sorted, 17));  // -1

        System.out.println("5! = " + factorial(5));   // 120

        int[] unsorted = {3, 1, 4, 1, 5, 9, 2, 6};
        Arrays.sort(unsorted);
        System.out.println("sorted = " + Arrays.toString(unsorted));
    }
}
