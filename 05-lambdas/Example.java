import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Runnable demo of lambdas, the built-in functional interfaces, composition,
 * and method references.
 *
 * Run:
 *   javac Example.java
 *   java Example
 */
public class Example {

    // Your own functional interface (one abstract method).
    @FunctionalInterface
    interface Greeter {
        String greet(String name);
    }

    public static void main(String[] args) {
        // A lambda implements the single method of Greeter.
        Greeter greeter = name -> "Hi " + name;
        System.out.println(greeter.greet("Sam"));

        // Predicate: a boolean test
        Predicate<String> isLong = s -> s.length() > 4;
        System.out.println("isLong(\"hello\") = " + isLong.test("hello"));
        System.out.println("isLong(\"hi\")    = " + isLong.test("hi"));
        System.out.println("negate on \"hi\"   = " + isLong.negate().test("hi"));

        // Function: transform
        Function<String, Integer> length = String::length;   // method reference
        System.out.println("length(\"abc\") = " + length.apply("abc"));

        // Consumer: do something, return nothing
        Consumer<String> printer = System.out::println;      // method reference
        printer.accept("printed via Consumer");

        // Supplier: produce a value from nothing
        Supplier<String> greeting = () -> "fresh value";
        System.out.println("supplier gave: " + greeting.get());

        // BiFunction: two inputs -> one output
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("add(3, 4) = " + add.apply(3, 4));

        // Composition
        Function<Integer, Integer> doubleIt = x -> x * 2;
        Function<Integer, Integer> plusOne  = x -> x + 1;
        System.out.println("andThen(5) = " + doubleIt.andThen(plusOne).apply(5)); // (5*2)+1 = 11
        System.out.println("compose(5) = " + doubleIt.compose(plusOne).apply(5)); // (5+1)*2 = 12
    }
}
