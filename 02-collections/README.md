# 02 — Collections

The Collections Framework is the set of ready-made data containers in
`java.util`. You'll reach for these every single day. The three families:

| Family | Interface | Common classes | Keeps order? | Duplicates? |
|--------|-----------|----------------|--------------|-------------|
| Sequence | `List<E>` | `ArrayList`, `LinkedList` | yes (insertion) | yes |
| Unique set | `Set<E>` | `HashSet`, `LinkedHashSet`, `TreeSet` | depends | **no** |
| Key→value | `Map<K,V>` | `HashMap`, `LinkedHashMap`, `TreeMap` | depends | keys unique |

> A `Map` is technically not a `Collection`, but it lives in the same framework
> and you use it constantly, so we cover it here.

## List — an ordered, index-addressable sequence

```java
List<String> names = new ArrayList<>();
names.add("ana");          // append
names.add("bob");
names.get(0);              // "ana"
names.set(1, "bea");       // replace index 1
names.remove("ana");       // remove by value
names.contains("bea");     // true
names.size();              // 1
for (String n : names) { ... }   // iterate
```

Use **`ArrayList`** by default (fast random access). `LinkedList` is rarely worth it.

## Set — a bag of *unique* elements

```java
Set<String> seen = new HashSet<>();
seen.add("x");
seen.add("x");             // ignored, already present
seen.contains("x");        // true, and this check is O(1)
seen.size();               // 1
```

- `HashSet` — fastest, no order.
- `LinkedHashSet` — keeps insertion order.
- `TreeSet` — keeps elements **sorted**.

The killer feature: `contains` is near-instant. If you ever write a nested loop to
check "have I seen this before?", a `Set` (or `Map`) usually replaces it.

## Map — look up a value by a key

```java
Map<String, Integer> ages = new HashMap<>();
ages.put("ana", 30);
ages.get("ana");                 // 30
ages.get("zzz");                 // null  (key not present)
ages.getOrDefault("zzz", 0);     // 0     (safer)
ages.containsKey("ana");         // true
ages.put("ana", 31);             // overwrites

// the everyday "count things" idiom:
ages.merge("ana", 1, Integer::sum);   // add 1 to ana's value, or start at 1

for (Map.Entry<String, Integer> e : ages.entrySet()) {
    System.out.println(e.getKey() + " -> " + e.getValue());
}
```

`getOrDefault` and `merge` are the two methods that make counting/grouping clean.

---

## Challenges (in order)

1. **WordFrequency.java** — count how many times each word appears (Map).
2. **RemoveDuplicates.java** — remove duplicates from a list but keep first-seen order (Set).
3. **FirstUniqueChar.java** — find the first character that appears exactly once.

Run the demo first:

```powershell
javac Example.java
java Example
```
