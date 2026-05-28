/**
 * CHALLENGE 3 — Generic Stack                                    [medium]
 *
 * Implement a LIFO (last-in, first-out) stack for ANY type T, backed by
 * your own storage. Do NOT use java.util.Stack — build it yourself.
 *
 * Requirements:
 *   - push(T item)   add to the top
 *   - pop()          remove and return the top item
 *   - peek()         return the top item WITHOUT removing it
 *   - isEmpty()      true when there are no items
 *   - size()         number of items
 *
 * Tip: an ArrayList<T> makes a fine backing store (add/remove at the end).
 */
import java.util.ArrayList;
import java.util.List;

public class GenericStack<T> {

    // TODO: add a backing field, e.g. a List<T>

    public void push(T item) {
        // TODO
    }

    public T pop() {
        // TODO: remove and return the top; you decide what to do if empty
        return null;
    }

    public T peek() {
        // TODO: return the top without removing
        return null;
    }

    public boolean isEmpty() {
        // TODO
        return true;
    }

    public int size() {
        // TODO
        return 0;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        GenericStack<String> s = new GenericStack<>();
        System.out.println("isEmpty = " + s.isEmpty() + "   (expected: true)");
        s.push("a");
        s.push("b");
        s.push("c");
        System.out.println("size    = " + s.size()    + "   (expected: 3)");
        System.out.println("peek    = " + s.peek()    + "   (expected: c)");
        System.out.println("pop     = " + s.pop()     + "   (expected: c)");
        System.out.println("pop     = " + s.pop()     + "   (expected: b)");
        System.out.println("size    = " + s.size()    + "   (expected: 1)");
        System.out.println("isEmpty = " + s.isEmpty() + "   (expected: false)");
    }
}
