# 10 — Design Patterns

A design pattern is a **named, reusable solution** to a problem that keeps coming up in
object-oriented code. They're not libraries or syntax — they're *shapes* you arrange
your classes and interfaces into. You already have the raw materials (classes,
interfaces, polymorphism); patterns are recipes for combining them well.

This is the capstone: it puts your OOP skills to work. We cover three of the most
useful, all from the classic "Gang of Four" catalog. (The `java-design-patterns-master`
folder next to this one has dozens more once you're hungry for them.)

## Strategy — swap an algorithm at runtime

**Problem:** you need different behaviors for the same task (different ways to pay,
sort, compress) and want to choose at runtime without a giant `if/else`.

**Shape:** define an interface for the behavior; each concrete class is one strategy;
a "context" holds a strategy and delegates to it.

```java
interface PaymentStrategy { void pay(int amount); }
class CreditCard implements PaymentStrategy { public void pay(int a){...} }
class PayPal     implements PaymentStrategy { public void pay(int a){...} }

class Checkout {
    private PaymentStrategy strategy;
    Checkout(PaymentStrategy s) { this.strategy = s; }
    void confirm(int amount) { strategy.pay(amount); }   // delegates
}
```

> A lambda IS a one-method strategy. Strategy is just this idea made explicit with
> named types — which is why it clicked once you learned interfaces.

## Factory — centralize object creation

**Problem:** you want to create one of several related objects based on some input,
without scattering `new` calls (and `switch`es) all over your code.

**Shape:** a factory method takes a key/type and returns the right implementation,
hidden behind a common interface.

```java
interface Shape { double area(); }
class Circle implements Shape { ... }
class Square implements Shape { ... }

class ShapeFactory {
    static Shape create(String kind) {
        return switch (kind) {
            case "circle" -> new Circle(...);
            case "square" -> new Square(...);
            default -> throw new IllegalArgumentException(kind);
        };
    }
}
```

Callers ask the factory for a `Shape` and never need to know the concrete classes.

## Observer — broadcast changes to subscribers

**Problem:** when one object changes, several others need to react — and you don't want
the source to be hard-wired to each of them.

**Shape:** a "subject" keeps a list of observers and notifies them all on change.
This is how event listeners, pub/sub, and UI bindings work.

```java
interface Observer { void update(String news); }

class NewsAgency {
    private final List<Observer> subscribers = new ArrayList<>();
    void subscribe(Observer o) { subscribers.add(o); }
    void publish(String news) {
        for (Observer o : subscribers) o.update(news);   // notify everyone
    }
}
```

---

## Challenges (in order)

1. **StrategyPattern.java** — pluggable payment methods behind one interface.
2. **FactoryPattern.java** — a shape factory that builds the right `Shape`.
3. **ObserverPattern.java** — a news agency that notifies all its subscribers.

Run the demo first:

```powershell
javac Example.java
java Example
```
