/**
 * CHALLENGE 1 — Strategy pattern                                [medium]
 *
 * Build a checkout that can pay using different methods, chosen at runtime,
 * with NO if/else over the payment type inside Checkout.
 *
 * Requirements:
 *   - PaymentStrategy: an interface with  String pay(int amount);
 *     (return a message describing the payment)
 *   - CreditCard implements it -> returns "Paid <amount> with credit card"
 *   - PayPal     implements it -> returns "Paid <amount> via PayPal"
 *   - Checkout holds a PaymentStrategy and has  String confirm(int amount)
 *     which simply delegates to the strategy.
 *
 * The point: Checkout works with ANY PaymentStrategy without knowing which one.
 */
public class StrategyPattern {

    interface PaymentStrategy {
        String pay(int amount);
    }

    // TODO: implement CreditCard and PayPal as static nested classes

    static class Checkout {
        // TODO: hold a PaymentStrategy (set via constructor) and delegate in confirm()
        Checkout(PaymentStrategy strategy) {
            // TODO
        }
        String confirm(int amount) {
            // TODO: delegate to the strategy
            return "";
        }
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        // Checkout card = new Checkout(new CreditCard());
        // Checkout pp   = new Checkout(new PayPal());
        // System.out.println(card.confirm(100));  // Paid 100 with credit card
        // System.out.println(pp.confirm(40));      // Paid 40 via PayPal
        System.out.println("Implement CreditCard / PayPal, then uncomment the test above.");
        System.out.println("Expected: 'Paid 100 with credit card' and 'Paid 40 via PayPal'");
    }
}
