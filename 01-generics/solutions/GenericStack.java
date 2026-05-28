import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * SOLUTION — Generic Stack
 *
 * Backed by an ArrayList. The "top" of the stack is the LAST element of the
 * list, because adding/removing at the end of an ArrayList is cheap (O(1)).
 */
public class GenericStack<T> {

    private final List<T> items = new ArrayList<>();

    public void push(T item) {
        items.add(item);
    }

    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("pop from empty stack");
        }
        return items.remove(items.size() - 1);
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("peek into empty stack");
        }
        return items.get(items.size() - 1);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }

    public static void main(String[] args) {
        GenericStack<String> s = new GenericStack<>();
        System.out.println("isEmpty = " + s.isEmpty());
        s.push("a");
        s.push("b");
        s.push("c");
        System.out.println("size    = " + s.size());
        System.out.println("peek    = " + s.peek());
        System.out.println("pop     = " + s.pop());
        System.out.println("pop     = " + s.pop());
        System.out.println("size    = " + s.size());
        System.out.println("isEmpty = " + s.isEmpty());
    }
}
