/**
 * SOLUTION — Strategy pattern
 *
 * Checkout depends only on the PaymentStrategy INTERFACE, so it can run any
 * payment method without a single if/else. Adding ApplePay later means writing
 * one new class — Checkout never changes. That's the strategy pattern's payoff.
 */
public class StrategyPattern {

    interface PaymentStrategy {
        String pay(int amount);
    }

    static class CreditCard implements PaymentStrategy {
        public String pay(int amount) { return "Paid " + amount + " with credit card"; }
    }

    static class PayPal implements PaymentStrategy {
        public String pay(int amount) { return "Paid " + amount + " via PayPal"; }
    }

    static class Checkout {
        private final PaymentStrategy strategy;
        Checkout(PaymentStrategy strategy) { this.strategy = strategy; }
        String confirm(int amount) { return strategy.pay(amount); }
    }

    public static void main(String[] args) {
        Checkout card = new Checkout(new CreditCard());
        Checkout pp   = new Checkout(new PayPal());
        System.out.println(card.confirm(100));
        System.out.println(pp.confirm(40));

        // Because PaymentStrategy has one method, a lambda is also a valid strategy:
        Checkout cash = new Checkout(amount -> "Paid " + amount + " in cash");
        System.out.println(cash.confirm(7));
    }
}
