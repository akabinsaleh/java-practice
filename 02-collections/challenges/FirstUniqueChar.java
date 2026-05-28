/**
 * CHALLENGE 3 — First unique character                          [medium]
 * (LeetCode #387, "First Unique Character in a String")
 *
 * Given a string, return the INDEX of the first character that appears
 * exactly once. If there is no such character, return -1.
 *
 * Examples:
 *   "leetcode"   -> 0   ('l' is first non-repeating)
 *   "loveleetcode" -> 2 ('v')
 *   "aabb"       -> -1
 *
 * Hint: first pass counts each character (a Map<Character,Integer>),
 *       second pass walks the string and returns the first index whose
 *       count is 1.
 */
public class FirstUniqueChar {

    static int firstUniqChar(String s) {
        // TODO: implement
        return -1;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        System.out.println(firstUniqChar("leetcode")     + "   (expected: 0)");
        System.out.println(firstUniqChar("loveleetcode") + "   (expected: 2)");
        System.out.println(firstUniqChar("aabb")         + "   (expected: -1)");
    }
}
