import java.util.HashMap;
import java.util.Map;

/**
 * SOLUTION — First unique character
 *
 * Two passes:
 *   1. Count every character.
 *   2. Walk the string again; the first char with count 1 wins.
 * Two passes is O(n) — much better than checking each char against all others (O(n^2)).
 */
public class FirstUniqueChar {

    static int firstUniqChar(String s) {
        Map<Character, Integer> counts = new HashMap<>();
        for (char c : s.toCharArray()) {
            counts.merge(c, 1, Integer::sum);
        }
        for (int i = 0; i < s.length(); i++) {
            if (counts.get(s.charAt(i)) == 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(firstUniqChar("leetcode"));
        System.out.println(firstUniqChar("loveleetcode"));
        System.out.println(firstUniqChar("aabb"));
    }
}
