/**
 * CHALLENGE 3 — try-with-resources                              [medium]
 *
 * Build a class that implements AutoCloseable so it can be used in a
 * try-with-resources block and gets closed automatically.
 *
 * Requirements:
 *   - The class (call it FileHandle) implements AutoCloseable.
 *   - Its constructor prints "opened: <name>".
 *   - A method write(text) prints "writing: <text>".
 *   - close() prints "closed: <name>".
 *   - In main, open it inside a try(...) block and call write once.
 *     You should see opened -> writing -> closed, with close happening
 *     AUTOMATICALLY (you never call close yourself).
 *
 * AutoCloseable.close() is declared to throw Exception; you can narrow or drop
 * that since you don't actually throw anything.
 */
public class AutoCloseResource {

    // TODO: implement FileHandle as a static nested class implementing AutoCloseable
    // static class FileHandle implements AutoCloseable { ... }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        // TODO: use FileHandle in a try-with-resources block, e.g.:
        // try (FileHandle f = new FileHandle("notes.txt")) {
        //     f.write("hello");
        // }
        System.out.println("Implement FileHandle, then open it in a try(...) block above.");
        System.out.println("Expected output order: opened -> writing -> closed");
    }
}
