/**
 * SOLUTION — Custom checked exception
 *
 * InsufficientFundsException extends Exception, so it's CHECKED: the compiler
 * forces withdraw() to declare `throws` and forces callers to handle it.
 * We check the condition BEFORE mutating, so a failed withdrawal leaves the
 * balance untouched.
 */
public class BankAccount {

    static class InsufficientFundsException extends Exception {
        public InsufficientFundsException(String msg) {
            super(msg);
        }
    }

    private int balance;

    public BankAccount(int startingBalance) {
        this.balance = startingBalance;
    }

    public void deposit(int amount) {
        balance += amount;
    }

    public void withdraw(int amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                "tried to withdraw " + amount + " but balance is only " + balance);
        }
        balance -= amount;
    }

    public int getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccount acc = new BankAccount(100);
        acc.deposit(50);
        System.out.println("balance = " + acc.getBalance());

        try {
            acc.withdraw(1000);
        } catch (InsufficientFundsException e) {
            System.out.println("blocked: " + e.getMessage());
        }
        System.out.println("balance unchanged = " + acc.getBalance());

        try {
            acc.withdraw(120);
            System.out.println("withdrew 120, balance = " + acc.getBalance());
        } catch (InsufficientFundsException e) {
            System.out.println("blocked: " + e.getMessage());
        }
    }
}
