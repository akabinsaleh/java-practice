/**
 * CHALLENGE 3 — Valid palindrome                                [medium]
 * (LeetCode #125)
 *
 * Return true if the string reads the same forward and backward, considering
 * ONLY letters and digits and IGNORING case.
 *
 * Examples:
 *   "A man, a plan, a canal: Panama"  -> true
 *   "race a car"                       -> false
 *   ""                                  -> true
 *
 * Use two pointers from the outside in. Skip any character that isn't a letter
 * or digit (Character.isLetterOrDigit helps). Compare the two ends lower-cased;
 * if they ever differ, it's not a palindrome.
 */
public class ValidPalindrome {

    static boolean isPalindrome(String s) {
        // TODO: two pointers lo and hi, skip non-alphanumerics, compare
        return false;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama") + "   (expected: true)");
        System.out.println(isPalindrome("race a car")                     + "   (expected: false)");
        System.out.println(isPalindrome("")                               + "   (expected: true)");
        System.out.println(isPalindrome("0P")                             + "   (expected: false)");
    }
}
