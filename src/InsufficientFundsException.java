/**
 * InsufficientFundsException.java
 * Checked exception thrown when a withdrawal needs more money than is available.
 *
 * OWNER: Person A
 */
public class InsufficientFundsException extends Exception {

    private double shortage; // the amount of money that is missing

    /**
     * Passes the message "Insufficient funds: short by X" to the superclass,
     * where X is the shortage with 2 digits after the decimal point.
     * Example: Insufficient funds: short by 750.00
     */
    public InsufficientFundsException(double shortage) {
        super("TODO (A)"); // TODO (A): build the real message (super must stay the first line)
        // TODO (A): store the shortage
    }

    public double getShortage() {
        // TODO (A)
        return 0;
    }
}
