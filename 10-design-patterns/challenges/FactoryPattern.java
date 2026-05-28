/**
 * CHALLENGE 2 — Factory pattern                                 [medium]
 *
 * Create shapes by name, without callers ever using `new Circle(...)` directly.
 *
 * Requirements:
 *   - Shape: interface with  double area();
 *   - Circle(radius) implements Shape -> area = PI * r * r
 *   - Square(side)   implements Shape -> area = side * side
 *   - ShapeFactory.create(kind, size) returns the right Shape:
 *       "circle" -> a Circle, "square" -> a Square,
 *       anything else -> throw IllegalArgumentException.
 *
 * Tip: records make Circle/Square one-liners, or use normal classes — your call.
 */
public class FactoryPattern {

    interface Shape {
        double area();
    }

    // TODO: implement Circle and Square (records or classes)

    static class ShapeFactory {
        static Shape create(String kind, double size) {
            // TODO: return new Circle/Square based on kind; throw on unknown
            return null;
        }
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        Shape c = ShapeFactory.create("circle", 2);
        Shape s = ShapeFactory.create("square", 3);
        System.out.printf("circle area = %.2f   (expected: 12.57)%n", c == null ? -1.0 : c.area());
        System.out.printf("square area = %.2f   (expected: 9.00)%n",  s == null ? -1.0 : s.area());
        try {
            ShapeFactory.create("triangle", 1);
            System.out.println("expected an exception for 'triangle' but none was thrown");
        } catch (IllegalArgumentException e) {
            System.out.println("correctly rejected unknown shape: " + e.getMessage());
        }
    }
}
