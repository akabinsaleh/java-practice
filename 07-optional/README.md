# 07 — Optional

`Optional<T>` is a box that holds **either one value or nothing**. It exists to kill
the most common bug in Java: the `NullPointerException`. Instead of returning `null`
and hoping the caller checks, you return an `Optional` and the type system *reminds*
them there might be no value.

## The problem

```java
User u = findUser("zzz");   // returns null if not found
System.out.println(u.getName());   // 💥 NullPointerException if null
```

`null` carries no warning. `Optional` makes "might be absent" part of the signature:

```java
Optional<User> u = findUser("zzz");   // the type screams "maybe empty!"
```

## Creating an Optional

```java
Optional.of(value)          // value MUST be non-null (throws if null)
Optional.ofNullable(value)  // value may be null -> gives empty if it is
Optional.empty()            // explicitly nothing
```

A method that might not find something should return one of these.

## Getting the value out — safely

```java
opt.isPresent()        // true if there's a value
opt.isEmpty()          // true if not (Java 11+)

opt.orElse(fallback)         // the value, or fallback if empty
opt.orElseGet(() -> compute) // like orElse but the fallback is lazy (only built if needed)
opt.orElseThrow()            // the value, or throw NoSuchElementException
opt.orElseThrow(() -> new MyException("nope"))

opt.ifPresent(v -> use(v))   // run code only if present
```

> Avoid `opt.get()` — it throws if empty, which defeats the purpose. Prefer the methods above.

## Transforming without unwrapping

This is where Optional shines — chain operations and absence flows through safely:

```java
Optional<String> name = findUser("ana")   // Optional<User>
        .map(User::getName)                // Optional<String>  (empty stays empty)
        .filter(n -> !n.isBlank());

String display = name.orElse("guest");
```

- `map(f)` — transform the value if present; if empty, stays empty (no NPE possible).
- `filter(p)` — keep the value only if it passes the test, else becomes empty.
- `flatMap(f)` — like map, but when `f` itself returns an `Optional` (avoids `Optional<Optional<X>>`).

## map vs flatMap

If your function returns a plain value, use `map`. If it returns *another Optional*,
use `flatMap` to keep it flat:

```java
// getAddress() returns Optional<Address>
Optional<String> city = findUser("ana")
        .flatMap(User::getAddress)   // flatMap, because getAddress returns Optional
        .map(Address::getCity);      // map, because getCity returns a plain String
```

---

## Challenges (in order)

1. **FindUser.java** — return an `Optional` from a lookup, and handle "not found".
2. **FirstEven.java** — return the first even number as an `Optional`.
3. **ChainOptional.java** — dig through nested optionals with `flatMap`/`map`.

Run the demo first:

```powershell
javac Example.java
java Example
```
