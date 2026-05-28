/**
 * Runnable demo of enums: plain constants, fields + constructor + method,
 * switch, and constant-specific behavior.
 *
 * Run:
 *   javac Example.java
 *   java Example
 */
public class Example {

    // Plain enum.
    enum Day { MONDAY, SATURDAY, SUNDAY }

    // Enum with a field, constructor, and method.
    enum Coin {
        PENNY(1), NICKEL(5), DIME(10), QUARTER(25);

        private final int cents;
        Coin(int cents) { this.cents = cents; }
        int cents() { return cents; }
    }

    // Enum with constant-specific behavior (each constant overrides apply).
    enum Operation {
        PLUS  { public int apply(int a, int b) { return a + b; } },
        MINUS { public int apply(int a, int b) { return a - b; } },
        TIMES { public int apply(int a, int b) { return a * b; } };

        public abstract int apply(int a, int b);
    }

    public static void main(String[] args) {
        // values() and a for-each
        System.out.print("All days: ");
        for (Day d : Day.values()) System.out.print(d + " ");
        System.out.println();

        // switch over an enum
        Day today = Day.SATURDAY;
        String kind = switch (today) {
            case SATURDAY, SUNDAY -> "weekend";
            default -> "weekday";
        };
        System.out.println(today + " is a " + kind);

        // fields + methods on constants
        System.out.println("A quarter is " + Coin.QUARTER.cents() + " cents");
        int total = 0;
        for (Coin c : Coin.values()) total += c.cents();
        System.out.println("One of each coin = " + total + " cents");

        // constant-specific behavior
        System.out.println("PLUS:  " + Operation.PLUS.apply(6, 4));
        System.out.println("TIMES: " + Operation.TIMES.apply(6, 4));

        // valueOf
        System.out.println("valueOf(\"DIME\") = " + Coin.valueOf("DIME").cents() + " cents");
    }
}
