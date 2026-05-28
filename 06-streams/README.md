# 06 — Streams

A **Stream** is a pipeline for processing a sequence of elements. Instead of writing
loops with mutable counters and temporary lists, you describe *what* you want
("keep the evens, double them, add them up") and the stream does the *how*.

This builds directly on lambdas (topic 05) — every stream operation takes one.

## The shape of every pipeline

```
source  ->  zero or more intermediate ops  ->  one terminal op
```

```java
int sum = numbers.stream()        // source
    .filter(n -> n % 2 == 0)      // intermediate: keep evens
    .mapToInt(n -> n * 2)         // intermediate: double each
    .sum();                       // terminal: produce a result
```

- **Source**: `list.stream()`, `Stream.of(1,2,3)`, `Arrays.stream(arr)`.
- **Intermediate** ops are *lazy* — they don't run until a terminal op asks for results. They return another stream, so they chain.
- **Terminal** op triggers the work and produces a value/collection. A stream can only be used **once**.

## The operations you'll use constantly

**Intermediate:**
```java
.filter(p)          // keep elements where predicate p is true
.map(f)             // transform each element with function f
.sorted()           // natural order  /  .sorted(comparator)
.distinct()         // drop duplicates
.limit(n) / .skip(n)
```

**Terminal:**
```java
.collect(Collectors.toList())     // gather into a List
.count()                          // how many
.forEach(c)                       // do something with each
.reduce(0, Integer::sum)          // fold into one value
.anyMatch(p) / .allMatch(p)       // boolean checks
.findFirst()                      // Optional of the first (see topic 07)
```

## Collectors — the powerful terminal

```java
import static java.util.stream.Collectors.*;

words.stream().collect(toList());
words.stream().collect(joining(", "));               // "a, b, c"
words.stream().collect(groupingBy(String::length));  // Map<Integer, List<String>>
words.stream().collect(partitioningBy(s -> s.length() > 3)); // Map<Boolean, List<String>>
```

`groupingBy` is the stream version of "bucket these items by some key" — extremely common.

## Primitive streams

For numbers, `IntStream`/`LongStream`/`DoubleStream` add `sum()`, `average()`, `max()`:

```java
IntStream.rangeClosed(1, 5).sum();        // 15
list.stream().mapToInt(Integer::intValue).average();  // OptionalDouble
```

## A note: don't reuse a stream

```java
Stream<String> s = list.stream();
s.count();
s.count();   // IllegalStateException — stream already consumed
```

---

## Challenges (in order)

1. **SumEvens.java** — sum the even numbers using a stream (no manual loop).
2. **NamesToUpper.java** — uppercase, sort, and collect names into a list.
3. **GroupByLength.java** — group words into a `Map` keyed by their length.

Run the demo first:

```powershell
javac Example.java
java Example
```
