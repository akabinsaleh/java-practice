import java.util.ArrayList;
import java.util.List;

/**
 * SOLUTION — Observer pattern
 *
 * NewsAgency keeps a list of subscribers and, on publish, loops over them
 * calling update(). It has zero knowledge of what each observer DOES with the
 * news — it only knows the Observer interface. That decoupling is the whole
 * point: this is how event systems and pub/sub work everywhere.
 */
public class ObserverPattern {

    interface Observer {
        void update(String news);
    }

    static class NewsAgency {
        private final List<Observer> subscribers = new ArrayList<>();

        void subscribe(Observer o) {
            subscribers.add(o);
        }

        void publish(String news) {
            for (Observer o : subscribers) {
                o.update(news);
            }
        }
    }

    public static void main(String[] args) {
        NewsAgency agency = new NewsAgency();
        agency.subscribe(news -> System.out.println("Phone got: " + news));
        agency.subscribe(news -> System.out.println("TV got: " + news));
        agency.publish("Breaking: you implemented Observer!");
    }
}
