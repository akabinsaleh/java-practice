/**
 * SOLUTION — Traffic light cycle
 *
 * Using ordinal() + modulo keeps next() correct even if you reorder or add
 * lights: it always wraps around to the start. (A switch would also work but
 * needs updating whenever the constants change.)
 */
public enum TrafficLight {

    GREEN, YELLOW, RED;

    public TrafficLight next() {
        TrafficLight[] all = values();
        return all[(ordinal() + 1) % all.length];
    }

    public static void main(String[] args) {
        TrafficLight light = GREEN;
        for (int i = 0; i < 4; i++) {
            System.out.println(light + " -> " + light.next());
            light = light.next();
        }
    }
}
