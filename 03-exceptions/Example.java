/**
 * Runnable demo of exceptions: try/catch/finally, unchecked throwing,
 * a custom exception, and try-with-resources.
 *
 * Run:
 *   javac Example.java
 *   java Example
 */
public class Example {

    // A custom (unchecked) exception.
    static class TemperatureException extends RuntimeException {
        public TemperatureException(String msg) { super(msg); }
    }

    // A resource that closes itself.
    static class Door implements AutoCloseable {
        Door() { System.out.println("  door opened"); }
        void walkThrough() { System.out.println("  walked through"); }
        @Override public void close() { System.out.println("  door closed (automatic)"); }
    }

    static void checkTemperature(int celsius) {
        if (celsius > 100) {
            throw new TemperatureException("too hot: " + celsius);
        }
        System.out.println("temperature ok: " + celsius);
    }

    public static void main(String[] args) {
        // try / catch / finally
        try {
            int result = 10 / 0;            // throws ArithmeticException
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("caught: " + e.getMessage());
        } finally {
            System.out.println("finally always runs");
        }

        // throwing & catching a custom exception
        checkTemperature(20);
        try {
            checkTemperature(150);
        } catch (TemperatureException e) {
            System.out.println("caught custom: " + e.getMessage());
        }

        // try-with-resources: close() is guaranteed
        System.out.println("entering try-with-resources:");
        try (Door door = new Door()) {
            door.walkThrough();
        }
        System.out.println("done");
    }
}
