/**
 * Account.java
 * Abstract base class for every bank account.
 *
 * OWNER: Person A
 */
public abstract class Account {

    private String accountNumber;
    private String owner;
    // protected so SavingsAccount and CheckingAccount can change it directly
    // in monthlyUpdate() and in CheckingAccount.withdraw()
    protected double balance;

    /** Initializes the three data fields. */
    public Account(String accountNumber, String owner, double balance) {
        // TODO (A)
    }

    public String getAccountNumber() {
        // TODO (A)
        return null;
    }

    public String getOwner() {
        // TODO (A)
        return null;
    }

    public double getBalance() {
        // TODO (A)
        return 0;
    }

    /**
     * Adds the amount to the balance.
     * @throws IllegalArgumentException "Amount must be positive" if amount is zero or negative
     */
    public void deposit(double amount) {
        // TODO (A)
    }

    /**
     * Subtracts the amount from the balance.
     * @throws IllegalArgumentException if amount is zero or negative
     * @throws InsufficientFundsException if amount is greater than the balance
     */
    public void withdraw(double amount) throws InsufficientFundsException {
        // TODO (A)
    }

    /** Each subclass applies its own monthly interest or fee. */
    public abstract void monthlyUpdate();

    /**
     * Returns accountNumber, owner and balance separated by commas,
     * balance with 2 digits after the decimal point.
     * Example: 1001, Ahmed Ali, 5000.00
     * NOTE: Bank.writeToFile / readFromFile depend on this exact format.
     */
    @Override
    public String toString() {
        // TODO (A)
        return "";
    }
}
