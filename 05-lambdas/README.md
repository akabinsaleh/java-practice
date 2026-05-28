# 05 — Lambdas & Functional Interfaces

You already know interfaces. A **lambda** is just a short way to write an implementation
of an interface that has exactly **one** abstract method. That's the whole idea.

## Functional interface = one abstract method

```java
@FunctionalInterface
interface Greeter {
    String greet(String name);     // exactly ONE abstract method
}
```

The old way (anonymous class) vs the lambda way — *identical behavior*:

```java
Greeter a = new Greeter() {
    public String greet(String name) { return "Hi " + name; }
};

Greeter b = name -> "Hi " + name;   // same thing, as a lambda
```

A lambda is `(parameters) -> body`. The compiler figures out the types from the interface.

## Lambda syntax, from verbose to terse

```java
(String a, String b) -> { return a + b; }   // full
(a, b) -> { return a + b; }                  // types inferred
(a, b) -> a + b                              // single expression: no braces, no return
x -> x * 2                                   // one param: parentheses optional
() -> 42                                     // no params
```

## You rarely define your own — use the built-ins

`java.util.function` ships the ones you need 95% of the time:

| Interface | Method | Means | Example |
|-----------|--------|-------|---------|
| `Predicate<T>` | `test(T) -> boolean` | a yes/no test | `s -> s.isEmpty()` |
| `Function<T,R>` | `apply(T) -> R` | transform T into R | `s -> s.length()` |
| `Consumer<T>` | `accept(T) -> void` | do something, return nothing | `s -> System.out.println(s)` |
| `Supplier<T>` | `get() -> T` | produce a value from nothing | `() -> new Random().nextInt()` |
| `BiFunction<T,U,R>` | `apply(T,U) -> R` | two inputs, one output | `(a, b) -> a + b` |

```java
Predicate<String> isEmpty = s -> s.isEmpty();
isEmpty.test("");      // true

Function<String, Integer> len = s -> s.length();
len.apply("hello");    // 5
```

## Composing functions

`Function` can be chained:

```java
Function<Integer, Integer> doubleIt = x -> x * 2;
Function<Integer, Integer> plusOne  = x -> x + 1;

doubleIt.andThen(plusOne).apply(5);  // (5*2)+1 = 11   [doubleIt first]
doubleIt.compose(plusOne).apply(5);  // (5+1)*2 = 12   [plusOne first]
```

`Predicate` composes too: `.and()`, `.or()`, `.negate()`.

## Method references — even shorter lambdas

When a lambda just calls one existing method, replace it with `Class::method`:

```java
s -> System.out.println(s)   becomes   System.out::println
s -> s.toUpperCase()         becomes   String::toUpperCase
s -> Integer.parseInt(s)     becomes   Integer::parseInt
```

---

## Challenges (in order)

1. **Calculator.java** — define your own functional interface and drive it with lambdas.
2. **FilterNames.java** — use `Predicate` to keep only the names that pass a test.
3. **ComposeFunctions.java** — combine `Function`s with `andThen` / `compose`.

Run the demo first:

```powershell
javac Example.java
java Example
```
