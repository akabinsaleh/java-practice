import java.util.ArrayList;
import java.util.List;

/**
 * CHALLENGE 3 — Observer pattern                                [medium]
 *
 * A NewsAgency publishes headlines; any number of subscribers should be
 * notified automatically when it does.
 *
 * Requirements:
 *   - Observer: interface with  void update(String news);
 *   - NewsAgency:
 *       subscribe(Observer o)  -> add a subscriber
 *       publish(String news)   -> call update(news) on EVERY subscriber
 *   - In main, subscribe two observers (a lambda is fine since Observer has one
 *     method) and publish once; both should react.
 *
 * The point: NewsAgency doesn't know or care who is listening — it just
 * broadcasts. New subscriber types need zero changes to NewsAgency.
 */
public class ObserverPattern {

    interface Observer {
        void update(String news);
    }

    static class NewsAgency {
        // TODO: keep a List<Observer>; implement subscribe() and publish()
        void subscribe(Observer o) {
            // TODO
        }
        void publish(String news) {
            // TODO: notify every subscriber
        }
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        NewsAgency agency = new NewsAgency();
        agency.subscribe(news -> System.out.println("Phone got: " + news));
        agency.subscribe(news -> System.out.println("TV got: " + news));
        agency.publish("Breaking: you implemented Observer!");
        System.out.println("Expected: both 'Phone got:' and 'TV got:' lines above.");
    }
}
