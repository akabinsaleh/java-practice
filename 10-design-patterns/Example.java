import java.util.ArrayList;
import java.util.List;

/**
 * Runnable demo of all three patterns: Strategy, Factory, and Observer.
 *
 * Run:
 *   javac Example.java
 *   java Example
 */
public class Example {

    // ===== Strategy =========================================================
    interface SortStrategy { void sort(int[] data); }

    static class Ascending implements SortStrategy {
        public void sort(int[] data) { java.util.Arrays.sort(data); }
    }
    static class Descending implements SortStrategy {
        public void sort(int[] data) {
            java.util.Arrays.sort(data);
            for (int i = 0, j = data.length - 1; i < j; i++, j--) {
                int t = data[i]; data[i] = data[j]; data[j] = t;
            }
        }
    }
    static class Sorter {                       // the context
        private final SortStrategy strategy;
        Sorter(SortStrategy strategy) { this.strategy = strategy; }
        void run(int[] data) { strategy.sort(data); }
    }

    // ===== Factory ==========================================================
    interface Shape { double area(); }
    record Circle(double r) implements Shape { public double area() { return Math.PI * r * r; } }
    record Square(double s) implements Shape { public double area() { return s * s; } }

    static class ShapeFactory {
        static Shape create(String kind, double size) {
            return switch (kind) {
                case "circle" -> new Circle(size);
                case "square" -> new Square(size);
                default -> throw new IllegalArgumentException("unknown shape: " + kind);
            };
        }
    }

    // ===== Observer =========================================================
    interface Observer { void update(String news); }

    static class NewsAgency {
        private final List<Observer> subscribers = new ArrayList<>();
        void subscribe(Observer o) { subscribers.add(o); }
        void publish(String news) { subscribers.forEach(o -> o.update(news)); }
    }

    public static void main(String[] args) {
        // Strategy: same Sorter, different behavior injected
        int[] a = {3, 1, 2};
        new Sorter(new Ascending()).run(a);
        System.out.println("ascending  = " + java.util.Arrays.toString(a));
        new Sorter(new Descending()).run(a);
        System.out.println("descending = " + java.util.Arrays.toString(a));

        // Factory: ask for shapes by name
        Shape c = ShapeFactory.create("circle", 2);
        Shape s = ShapeFactory.create("square", 3);
        System.out.printf("circle area = %.2f%n", c.area());
        System.out.printf("square area = %.2f%n", s.area());

        // Observer: one publish reaches every subscriber
        NewsAgency agency = new NewsAgency();
        agency.subscribe(news -> System.out.println("Phone got: " + news));
        agency.subscribe(news -> System.out.println("TV got: " + news));
        agency.publish("Java 25 released!");
    }
}
