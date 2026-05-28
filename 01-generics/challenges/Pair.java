/**
 * CHALLENGE 1 — Generic Pair                                      [easy]
 *
 * Build a generic class Pair that holds TWO values which may be of
 * different types: a "first" of type K and a "second" of type V.
 *
 * Requirements:
 *   - Constructor Pair(K first, V second)
 *   - getFirst() returns the first value
 *   - getSecond() returns the second value
 *   - swap() returns a NEW Pair<V, K> with the values flipped
 *
 * Example:
 *   Pair<String, Integer> p = new Pair<>("age", 30);
 *   p.getFirst()  -> "age"
 *   p.getSecond() -> 30
 *   p.swap()      -> Pair(30, "age")
 */
public class Pair<K, V> {

    // TODO: declare two private final fields: first (K) and second (V)

    public Pair(K first, V second) {
        // TODO: assign the fields
    }

    public K getFirst() {
        // TODO: return first
        return null;
    }

    public V getSecond() {
        // TODO: return second
        return null;
    }

    public Pair<V, K> swap() {
        // TODO: return a new Pair with second and first flipped
        return null;
    }

    @Override
    public String toString() {
        return "(" + getFirst() + ", " + getSecond() + ")";
    }

    // ---- test harness: run this file to check your work ---------------------
    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("age", 30);
        System.out.println("first   = " + p.getFirst()  + "   (expected: age)");
        System.out.println("second  = " + p.getSecond() + "   (expected: 30)");
        System.out.println("swapped = " + p.swap()      + "   (expected: (30, age))");
    }
}
