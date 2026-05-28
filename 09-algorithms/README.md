# 09 — Algorithms

Topic 08 was about *structures*; this one is about *techniques* — the handful of
patterns that crack a huge fraction of interview problems. You already met one
(hashing). Here are four more you'll reuse constantly.

## 1. Hashing for pair-finding

When a problem asks "is there a pair / has this appeared before / what index held X",
a `HashMap` turns an O(n²) double loop into a single O(n) pass. (That's the **Two Sum**
challenge below.) The mental move: *as you scan, remember what you've seen so future
elements can look it up instantly.*

## 2. Two pointers

Use two indices that move toward each other (or in the same direction) instead of
nested loops. Classic on **sorted arrays** and **strings**.

```java
int lo = 0, hi = arr.length - 1;
while (lo < hi) {
    // compare/use arr[lo] and arr[hi], then move one or both inward
    lo++; hi--;
}
```

Great for: reversing in place, checking palindromes, finding a pair that sums to a
target in a *sorted* array.

## 3. Binary search

On a **sorted** array, halve the search space each step → O(log n). A million elements
is found in ~20 comparisons.

```java
int lo = 0, hi = arr.length - 1;
while (lo <= hi) {
    int mid = lo + (hi - lo) / 2;       // avoids overflow vs (lo+hi)/2
    if (arr[mid] == target) return mid;
    if (arr[mid] < target) lo = mid + 1;  // target is to the right
    else                   hi = mid - 1;  // target is to the left
}
return -1;
```

The two things people get wrong: the `lo <= hi` boundary and the `mid + 1 / mid - 1`
updates. Get those right and binary search is bulletproof.

## 4. Recursion (and memoization)

A function that calls itself on a smaller input. Every recursion needs a **base case**
(when to stop) and a **recursive case** (reduce toward the base).

```java
int factorial(int n) {
    if (n <= 1) return 1;        // base case
    return n * factorial(n - 1); // recursive case
}
```

Naive recursion can repeat work. **Fibonacci** is the textbook example: `fib(n)`
recomputes the same subproblems exponentially. **Memoization** — caching each result —
collapses it back to O(n). That cache is your first taste of *dynamic programming*.

## Sorting — you usually just call it

```java
int[] a = {3, 1, 2};
Arrays.sort(a);                       // ascending, in place

List<String> names = ...;
names.sort(Comparator.naturalOrder());
names.sort(Comparator.comparingInt(String::length));  // by length
names.sort(Comparator.reverseOrder());
```

Know that good sorts are O(n log n), and that sorting first often *enables* a two-pointer
or binary-search solution.

---

## Challenges (in order)

1. **TwoSum.java** — indices of the two numbers that add to a target. (hashing)
2. **BinarySearch.java** — find a target's index in a sorted array. (binary search)
3. **ValidPalindrome.java** — is the string a palindrome (ignoring case/non-letters)? (two pointers)
4. **Fibonacci.java** — nth Fibonacci number, then make it fast with memoization. (recursion)

Run the demo first:

```powershell
javac Example.java
java Example
```
