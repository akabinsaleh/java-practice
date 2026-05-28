# 03 — Exceptions

An exception is Java's way of saying "something went wrong here, and the normal
flow can't continue." Handling them well is the difference between a program that
crashes cryptically and one that fails gracefully.

## try / catch / finally

```java
try {
    int x = 10 / divisor;          // might throw ArithmeticException
    System.out.println(x);
} catch (ArithmeticException e) {
    System.out.println("can't divide by zero: " + e.getMessage());
} finally {
    System.out.println("this always runs (cleanup goes here)");
}
```

- `try` — the risky code.
- `catch` — runs only if a matching exception was thrown.
- `finally` — runs **no matter what** (success, failure, even a `return`). Use for cleanup.

You can catch multiple types:
```java
catch (IOException | NumberFormatException e) { ... }
```

## Checked vs unchecked — the big distinction

| | Checked | Unchecked (Runtime) |
|---|---------|---------------------|
| Examples | `IOException`, `SQLException` | `NullPointerException`, `IllegalArgumentException`, `ArithmeticException` |
| Extends | `Exception` | `RuntimeException` |
| Compiler forces handling? | **Yes** — must `catch` or declare `throws` | No |
| Means | "an expected external failure" | "a bug or misuse in the code" |

```java
// checked: the compiler makes you deal with it
void readFile() throws IOException { ... }

// unchecked: thrown freely, no 'throws' needed
void setAge(int age) {
    if (age < 0) throw new IllegalArgumentException("age can't be negative");
}
```

## Custom exceptions

Make your own when you want a meaningful, catchable error type:

```java
class InsufficientFundsException extends Exception {   // checked
    public InsufficientFundsException(String msg) { super(msg); }
}

throw new InsufficientFundsException("balance too low");
```

Extend `Exception` for checked, `RuntimeException` for unchecked.

## try-with-resources

If a class implements `AutoCloseable`, declare it in the `try(...)` header and Java
**closes it automatically** — even if an exception is thrown. No `finally` needed.

```java
try (var resource = new MyResource()) {
    resource.use();
}   // resource.close() is called here, guaranteed
```

This is how you should always work with files, streams, DB connections, etc.

---

## Challenges (in order)

1. **SafeDivide.java** — divide two ints, returning a fallback instead of crashing.
2. **BankAccount.java** — throw a *custom* checked exception when a withdrawal is too large.
3. **AutoCloseResource.java** — implement `AutoCloseable` and prove it closes via try-with-resources.

Run the demo first:

```powershell
javac Example.java
java Example
```
