/**
 * CHALLENGE 3 — Traffic light cycle                             [medium]
 *
 * A traffic light cycles GREEN -> YELLOW -> RED -> GREEN -> ...
 * Define the enum and a method next() that returns the following light.
 *
 * Examples:
 *   TrafficLight.GREEN.next()  -> YELLOW
 *   TrafficLight.YELLOW.next() -> RED
 *   TrafficLight.RED.next()    -> GREEN
 *
 * Tip: a switch works, or you can use ordinal() + values() arithmetic
 *      (next index = (ordinal() + 1) % values().length).
 */
public enum TrafficLight {

    // TODO: define the constants in cycle order
    // GREEN, YELLOW, RED;

    PLACEHOLDER;   // <-- replace with GREEN, YELLOW, RED

    public TrafficLight next() {
        // TODO: return the next light in the cycle
        return this;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        TrafficLight light = TrafficLight.values()[0];
        for (int i = 0; i < 4; i++) {
            System.out.println(light + " -> " + light.next());
            light = light.next();
        }
        System.out.println("Expected cycle: GREEN->YELLOW->RED->GREEN ...");
    }
}
