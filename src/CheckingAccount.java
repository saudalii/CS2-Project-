/**
 * CheckingAccount.java
 * A checking account whose balance may go negative, down to -overdraftLimit.
 *
 * OWNER: Person A
 */
public class CheckingAccount extends Account {

    private double overdraftLimit;

    /**
     * @throws IllegalArgumentException if the overdraftLimit is negative
     *
     * IMPORTANT: a negative BALANCE is allowed here.
     * accounts.txt has account 2002 at -150.00 and it is a valid line.
     * Rejecting a negative starting balance is done in BankApp option 2 (Person C).
     */
    public CheckingAccount(String accountNumber, String owner, double balance, double overdraftLimit) {
        super(accountNumber, owner, balance);
        // TODO (A)
    }

    /**
     * Allowed if amount is not greater than balance + overdraftLimit.
     * Otherwise throws InsufficientFundsException.
     * Zero or negative amounts should still throw IllegalArgumentException.
     */
    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        // TODO (A)
    }

    /** Deducts a 10.00 fee, only if the balance is negative. */
    @Override
    public void monthlyUpdate() {
        // TODO (A)
    }

    /**
     * Starts with "C, ", then super.toString(), then the overdraft limit (2 decimals).
     * Example: C, 2001, Sara Omar, 1200.50, 500.00
     */
    @Override
    public String toString() {
        // TODO (A)
        return "";
    }
}
