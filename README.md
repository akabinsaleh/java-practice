# Java Learning Path

A hands-on roadmap that picks up **where you are now** — you already know Java up to
**polymorphism and interfaces** — and takes you through the rest of the language plus
the problem-solving skills you need for coding interviews (LeetCode-style).

Every topic teaches a concept, shows a worked example, then makes you *use* it on
graded challenges. Solutions are included, but try them yourself first.

---

## How it's organized

The 10 folders are numbered in the order you should learn them. Each builds on the last.

| # | Topic | What you'll learn |
|---|-------|-------------------|
| 01 | **generics** | Type parameters, generic classes & methods, bounded types, wildcards |
| 02 | **collections** | `List`, `Set`, `Map` — when to use which, and their everyday operations |
| 03 | **exceptions** | `try/catch/finally`, checked vs unchecked, custom exceptions, try-with-resources |
| 04 | **enums** | Enums with fields & methods, enums in `switch`, enums that implement interfaces |
| 05 | **lambdas** | Functional interfaces, lambda syntax, `Predicate`/`Function`/`Consumer`/`Supplier`, method references |
| 06 | **streams** | `filter`/`map`/`reduce`/`collect`, `sorted`, `distinct`, `groupingBy` |
| 07 | **optional** | `Optional` to handle "maybe no value" without `null` bugs |
| 08 | **data-structures** | Hash sets/maps, stacks, queues, linked lists, binary trees |
| 09 | **algorithms** | Two pointers, binary search, sorting, recursion + memoization |
| 10 | **design-patterns** | Applying your OOP skills: Strategy, Factory, Observer |

Topics 01–07 fill the gaps in the core language. Topics 08–09 are the classic
interview problem-solving toolkit. Topic 10 is a capstone that ties your OOP knowledge
together with real-world patterns.

---

## What's inside each topic folder

```
NN-topic/
  README.md          <- read this first: the concept, key syntax, a walkthrough
  Example.java       <- a runnable demo. Run it, read it, tweak it.
  challenges/        <- LeetCode-style problems as TODO stubs. Solve these.
  solutions/         <- full answers with comments explaining the approach.
```

**Recommended loop for each topic:**
1. Read `README.md`.
2. Run `Example.java` and play with it.
3. Open the `challenges/` files in order (the README lists the order). Implement the `TODO`.
4. Run your file — the `main` method prints your result next to the expected answer.
5. Stuck? Peek at `solutions/`. Compare *after* you've tried.

---

## How to run any file

You have **Java 25** installed (no build tool needed). Each `.java` file is standalone:
compile it, then run the class.

**PowerShell (Windows):**
```powershell
cd java-learning-path\01-generics
javac Example.java
java Example
```

**Run a challenge or solution:**
```powershell
cd 01-generics\challenges
javac Pair.java
java Pair
```

> Tip: Java 25 can also run a single file without compiling first:
> ```powershell
> java Example.java
> ```

Class names match file names (that's a Java rule). Files are named after the problem
(e.g. `TwoSum.java`) rather than numbered, because Java class names can't start with a
digit — the per-topic README gives the suggested order.

---

## Progress checklist

- [ ] 01 — generics
- [ ] 02 — collections
- [ ] 03 — exceptions
- [ ] 04 — enums
- [ ] 05 — lambdas
- [ ] 06 — streams
- [ ] 07 — optional
- [ ] 08 — data-structures
- [ ] 09 — algorithms
- [ ] 10 — design-patterns

Tick a box when you've done the reading **and** solved every challenge in that topic.

Happy learning. Build first, peek at solutions second.
