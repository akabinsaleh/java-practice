/**
 * SOLUTION — Factory pattern
 *
 * All the "which class do I build?" logic lives in ONE place: the factory.
 * Callers receive a Shape and stay blissfully unaware of Circle/Square. If a
 * new shape arrives, you edit the factory and nothing else.
 * (records give us a tiny, immutable Circle/Square with a built-in constructor.)
 */
public class FactoryPattern {

    interface Shape {
        double area();
    }

    record Circle(double radius) implements Shape {
        public double area() { return Math.PI * radius * radius; }
    }

    record Square(double side) implements Shape {
        public double area() { return side * side; }
    }

    static class ShapeFactory {
        static Shape create(String kind, double size) {
            return switch (kind) {
                case "circle" -> new Circle(size);
                case "square" -> new Square(size);
                default -> throw new IllegalArgumentException("unknown shape: " + kind);
            };
        }
    }

    public static void main(String[] args) {
        Shape c = ShapeFactory.create("circle", 2);
        Shape s = ShapeFactory.create("square", 3);
        System.out.printf("circle area = %.2f%n", c.area());
        System.out.printf("square area = %.2f%n", s.area());
        try {
            ShapeFactory.create("triangle", 1);
        } catch (IllegalArgumentException e) {
            System.out.println("correctly rejected unknown shape: " + e.getMessage());
        }
    }
}
