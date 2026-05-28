import java.util.List;

/**
 * Runnable demo of generics: a generic class, a generic method,
 * a bounded type parameter, and a wildcard.
 *
 * Run:
 *   javac Example.java
 *   java Example
 */
public class Example {

    // ---- A generic class ----------------------------------------------------
    // T is chosen by whoever creates the Box.
    static class Box<T> {
        private T value;
        public void set(T value) { this.value = value; }
        public T get() { return value; }
    }

    // ---- A generic method ---------------------------------------------------
    // <T> is declared before the return type. Works for any type.
    static <T> T firstOf(List<T> list) {
        return list.get(0);
    }

    // ---- A bounded generic method -------------------------------------------
    // T must be Comparable, so we're allowed to call compareTo().
    static <T extends Comparable<T>> T max(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    // ---- A wildcard --------------------------------------------------------
    // Accepts a list of Number OR any subtype (Integer, Double, ...).
    static double sum(List<? extends Number> numbers) {
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }

    public static void main(String[] args) {
        Box<String> stringBox = new Box<>();
        stringBox.set("hello generics");
        System.out.println("Box holds: " + stringBox.get());

        Box<Integer> intBox = new Box<>();
        intBox.set(42);
        System.out.println("Box holds: " + intBox.get());

        System.out.println("firstOf: " + firstOf(List.of("a", "b", "c")));

        System.out.println("max(3, 9): " + max(3, 9));
        System.out.println("max(\"apple\", \"banana\"): " + max("apple", "banana"));

        System.out.println("sum of ints: " + sum(List.of(1, 2, 3)));
        System.out.println("sum of doubles: " + sum(List.of(1.5, 2.5)));
    }
}
