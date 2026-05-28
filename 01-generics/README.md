# 01 — Generics

You already write classes and interfaces. Generics let you write them **once** and reuse
them for *any* type, while the compiler still checks types for you.

## The problem generics solve

Before generics, a "container of anything" used `Object`, and you had to cast:

```java
List list = new ArrayList();
list.add("hello");
String s = (String) list.get(0);  // cast, and it can blow up at runtime
```

With generics, the type travels *with* the container:

```java
List<String> list = new ArrayList<>();
list.add("hello");
String s = list.get(0);  // no cast, compiler guarantees it's a String
```

## Generic classes

A type parameter (`<T>`) is a placeholder for a type the caller chooses:

```java
class Box<T> {
    private T value;
    public void set(T value) { this.value = value; }
    public T get() { return value; }
}

Box<String> b = new Box<>();   // T becomes String here
b.set("hi");
String x = b.get();
```

`T` is just a convention (Type). Others you'll see: `E` (Element), `K`/`V` (Key/Value),
`N` (Number).

## Generic methods

A method can declare its own type parameter, written *before* the return type:

```java
static <T> T firstOf(List<T> list) {
    return list.get(0);
}
```

## Bounded type parameters

`<T extends Comparable<T>>` means "T can be any type, **as long as** it's comparable."
This lets you call `.compareTo()` inside the method:

```java
static <T extends Comparable<T>> T max(T a, T b) {
    return a.compareTo(b) >= 0 ? a : b;
}
```

## Wildcards: `?`

When you only *read* from a collection and don't care about the exact type:

- `List<? extends Number>` — "a list of Number or any subtype" (read-only-ish).
- `List<? super Integer>` — "a list you can add Integers to."

Mnemonic **PECS**: *Producer Extends, Consumer Super.*

## One gotcha: type erasure

Generics exist at compile time. At runtime the type info is "erased," so you can't do
`new T[]` or `if (x instanceof List<String>)`. Good to know; rarely blocks you early on.

---

## Challenges (do them in this order)

1. **Pair.java** — build a generic `Pair<K, V>` holding two values of (possibly) different types.
2. **GenericMax.java** — write a generic method that returns the max element of a list, using a bound.
3. **GenericStack.java** — implement a generic `Stack<T>` from scratch.

Run the demo first:

```powershell
javac Example.java
java Example
```
