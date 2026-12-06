/**
 * SavingsAccount.java
 * A savings account that earns monthly interest.
 *
 * OWNER: Person A
 */
public class SavingsAccount extends Account {

    private double interestRate; // annual rate in percent: 3.00 means 3%

    /**
     * @throws IllegalArgumentException if the balance or the interestRate is negative
     */
    public SavingsAccount(String accountNumber, String owner, double balance, double interestRate) {
        super(accountNumber, owner, balance);
        // TODO (A)
    }

    /** Adds one month of interest: balance * interestRate / 1200 */
    @Override
    public void monthlyUpdate() {
        // TODO (A)
    }

    /**
     * Starts with "S, ", then super.toString(), then the interest rate (2 decimals).
     * Example: S, 1001, Ahmed Ali, 5000.00, 3.00
     */
    @Override
    public String toString() {
        // TODO (A)
        return "";
    }
}
