/**
 * SOLUTION — Weekday enum
 *
 * The constants are the whole point of an enum. isWeekend() reads naturally
 * because `this` refers to whichever constant you called it on.
 */
public enum Weekday {

    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY;

    public boolean isWeekend() {
        return this == SATURDAY || this == SUNDAY;
    }

    public static void main(String[] args) {
        for (Weekday d : Weekday.values()) {
            System.out.println(d + " weekend? " + d.isWeekend());
        }
    }
}
