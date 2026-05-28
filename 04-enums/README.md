# 04 — Enums

An `enum` is a type with a **fixed, known set of values**. Use it whenever a variable
should only ever be one of a small list: days of the week, card suits, order status,
traffic-light colors. It's far safer than passing around `String` or `int` constants.

## The basics

```java
enum Day { MONDAY, TUESDAY, WEDNESDAY }   // three possible values, that's it

Day today = Day.MONDAY;
```

Every enum gives you these for free:

```java
Day.values()            // array of all constants: [MONDAY, TUESDAY, WEDNESDAY]
Day.valueOf("TUESDAY")  // the constant with that name
today.name()            // "MONDAY"
today.ordinal()         // 0  (its position, zero-based)
```

## Enums in switch

Clean and exhaustive — the compiler knows all the cases:

```java
String mood = switch (today) {
    case MONDAY    -> "ugh";
    case TUESDAY, WEDNESDAY -> "ok";
};
```

## Enums can have fields, a constructor, and methods

This is what makes Java enums powerful — each constant is a full object.

```java
enum Planet {
    EARTH(5.976e+24, 6.37814e6),
    MARS (6.421e+23, 3.3972e6);          // each constant calls the constructor

    private final double mass;
    private final double radius;

    Planet(double mass, double radius) { // constructor is implicitly private
        this.mass = mass;
        this.radius = radius;
    }

    double surfaceGravity() {
        return 6.67300E-11 * mass / (radius * radius);
    }
}

Planet.EARTH.surfaceGravity();   // call a method on a constant
```

## Constant-specific behavior

Each constant can override a method — great for "this value behaves differently":

```java
enum Operation {
    PLUS  { public int apply(int a, int b) { return a + b; } },
    TIMES { public int apply(int a, int b) { return a * b; } };

    public abstract int apply(int a, int b);
}

Operation.PLUS.apply(2, 3);   // 5
```

This is the enum-as-strategy trick: behavior lives *with* the value, no `if/switch` needed.

## Enums can implement interfaces

```java
interface Describable { String describe(); }

enum Size implements Describable {
    SMALL, LARGE;
    public String describe() { return "size is " + name().toLowerCase(); }
}
```

---

## Challenges (in order)

1. **Weekday.java** — an enum that knows whether it's a weekend.
2. **Operation.java** — an enum that performs `+ - * /` via constant-specific methods.
3. **TrafficLight.java** — an enum that returns the next light in the cycle.

Run the demo first:

```powershell
javac Example.java
java Example
```
