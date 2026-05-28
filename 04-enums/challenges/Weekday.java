/**
 * CHALLENGE 1 — Weekday enum                                      [easy]
 *
 * Define an enum with all seven days, then give it a method isWeekend()
 * that returns true only for SATURDAY and SUNDAY.
 *
 * Examples:
 *   Weekday.MONDAY.isWeekend()   -> false
 *   Weekday.SATURDAY.isWeekend() -> true
 *
 * Tip: a switch (or a simple `this == SATURDAY || this == SUNDAY`) works.
 */
public enum Weekday {

    // TODO: list the seven constants
    // MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY;

    PLACEHOLDER;   // <-- replace this line with the seven days above

    public boolean isWeekend() {
        // TODO: return true only for SATURDAY / SUNDAY
        return false;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        for (Weekday d : Weekday.values()) {
            System.out.println(d + " weekend? " + d.isWeekend());
        }
        System.out.println("Expected: only SATURDAY and SUNDAY are true.");
    }
}
