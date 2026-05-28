/**
 * CHALLENGE 2 — Custom checked exception                         [medium]
 *
 * Model a bank account that refuses to let you overdraw.
 *
 * Requirements:
 *   - Define a CUSTOM CHECKED exception: InsufficientFundsException
 *     (it must extend Exception, not RuntimeException).
 *   - deposit(amount) increases the balance.
 *   - withdraw(amount) decreases the balance, BUT if amount > balance it must
 *     THROW InsufficientFundsException with a helpful message, and the balance
 *     must stay unchanged.
 *   - getBalance() returns the current balance.
 *
 * Because the exception is checked, withdraw() must declare `throws`.
 */
public class BankAccount {

    // TODO: define the custom checked exception class here (can be a static nested class)
    // static class InsufficientFundsException extends Exception { ... }

    private int balance;

    public BankAccount(int startingBalance) {
        this.balance = startingBalance;
    }

    public void deposit(int amount) {
        // TODO
    }

    public void withdraw(int amount) /* TODO: throws InsufficientFundsException */ {
        // TODO: if amount > balance, throw; otherwise subtract
    }

    public int getBalance() {
        return balance;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(100);
        acc.deposit(50);
        System.out.println("balance = " + acc.getBalance() + "   (expected: 150)");

        // Once withdraw() declares `throws InsufficientFundsException`, wrap this in try/catch:
        // try {
        //     acc.withdraw(1000);
        // } catch (InsufficientFundsException e) {
        //     System.out.println("blocked: " + e.getMessage());
        // }
        // System.out.println("balance unchanged = " + acc.getBalance() + "   (expected: 150)");

        System.out.println("(uncomment the try/catch above once your exception exists)");
    }
}
