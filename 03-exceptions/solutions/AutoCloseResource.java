/**
 * SOLUTION — try-with-resources
 *
 * FileHandle implements AutoCloseable. Because we declare it in the try(...)
 * header, Java calls close() for us as soon as the block ends — whether it
 * ends normally or via an exception. Notice main() never calls close().
 */
public class AutoCloseResource {

    static class FileHandle implements AutoCloseable {
        private final String name;

        FileHandle(String name) {
            this.name = name;
            System.out.println("opened: " + name);
        }

        void write(String text) {
            System.out.println("writing: " + text);
        }

        @Override
        public void close() {
            System.out.println("closed: " + name);
        }
    }

    public static void main(String[] args) {
        try (FileHandle f = new FileHandle("notes.txt")) {
            f.write("hello");
        }
        // close() already ran automatically by this point.
    }
}
