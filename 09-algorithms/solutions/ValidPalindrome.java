/**
 * SOLUTION — Valid palindrome
 *
 * One pointer from each end. We skip anything that isn't a letter or digit, then
 * compare the two ends case-insensitively. The moment they disagree it's not a
 * palindrome; if the pointers cross without a mismatch, it is. O(n), no extra
 * string allocations.
 */
public class ValidPalindrome {

    static boolean isPalindrome(String s) {
        int lo = 0, hi = s.length() - 1;
        while (lo < hi) {
            while (lo < hi && !Character.isLetterOrDigit(s.charAt(lo))) lo++;
            while (lo < hi && !Character.isLetterOrDigit(s.charAt(hi))) hi--;
            if (Character.toLowerCase(s.charAt(lo)) != Character.toLowerCase(s.charAt(hi))) {
                return false;
            }
            lo++;
            hi--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println(isPalindrome("race a car"));
        System.out.println(isPalindrome(""));
        System.out.println(isPalindrome("0P"));
    }
}
