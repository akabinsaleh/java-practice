# 08 — Data Structures

This is where you start solving the kind of problems that show up in coding
interviews. The skill isn't memorizing — it's recognizing *which structure* makes a
problem easy. Pick the wrong one and you write a slow nested loop; pick the right one
and the solution is short and fast.

## Big-O in one minute

Big-O describes how runtime grows as input size `n` grows. You just need the vibes:

| Notation | Name | Example |
|----------|------|---------|
| O(1) | constant | `map.get(k)`, array index |
| O(log n) | logarithmic | binary search |
| O(n) | linear | one loop over the data |
| O(n log n) | linearithmic | a good sort |
| O(n²) | quadratic | nested loop over the same data — avoid when you can |

The recurring trick in this folder: replace an O(n²) "check everything against everything"
loop with an O(n) pass that uses a **HashSet/HashMap** for instant lookups.

## HashSet / HashMap — the workhorses

```java
Set<Integer> seen = new HashSet<>();
seen.add(3);
seen.contains(3);     // O(1) — this is the superpower

Map<Integer, Integer> indexOf = new HashMap<>();
indexOf.put(7, 0);
indexOf.get(7);       // O(1)
```

If a problem asks "have I seen this?", "is there a pair that...", "count of each..." —
reach for these first.

## Stack & Queue — use Deque

Don't use the legacy `Stack` class. Use `ArrayDeque` for both:

```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(1); stack.push(2);
stack.pop();       // 2  (LIFO: last in, first out)
stack.peek();      // 1

Deque<Integer> queue = new ArrayDeque<>();
queue.offer(1); queue.offer(2);
queue.poll();      // 1  (FIFO: first in, first out)
```

Stacks are perfect for "matching/undo/reverse" problems (parentheses, history).
Queues power breadth-first traversal.

## Linked list — a chain of nodes

Each node points to the next. There's no index; you follow `.next` until `null`.

```java
class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}
// 1 -> 2 -> 3 -> null
```

Great for understanding pointers/references. Reversing one is a classic interview question.

## Binary tree — each node has up to two children

```java
class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) { this.val = val; }
}
```

You explore trees with **recursion** (depth-first) or a **queue** (breadth-first).
Recursion on trees feels natural: "the answer for a node depends on the answers for
its children."

---

## Challenges (in order, easy → harder)

1. **ContainsDuplicate.java** — does the array have any repeated value? (HashSet)
2. **ValidParentheses.java** — are the brackets balanced and correctly nested? (Stack)
3. **ReverseLinkedList.java** — reverse a singly linked list. (pointers)
4. **MaxDepth.java** — height of a binary tree. (recursion)

Run the demo first:

```powershell
javac Example.java
java Example
```
