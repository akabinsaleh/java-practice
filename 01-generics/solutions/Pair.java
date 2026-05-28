/**
 * SOLUTION — Generic Pair
 *
 * Key idea: a class can declare more than one type parameter, <K, V>.
 * swap() returns a Pair<V, K> — the type parameters flip too, and the
 * compiler tracks that for us.
 */
public class Pair<K, V> {

    private final K first;
    private final V second;

    public Pair(K first, V second) {
        this.first = first;
        this.second = second;
    }

    public K getFirst() {
        return first;
    }

    public V getSecond() {
        return second;
    }

    public Pair<V, K> swap() {
        return new Pair<>(second, first);
    }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }

    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("age", 30);
        System.out.println("first   = " + p.getFirst());
        System.out.println("second  = " + p.getSecond());
        System.out.println("swapped = " + p.swap());
    }
}
