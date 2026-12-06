// Exception for when there is not enough money to withdraw
public class InsufficientFundsException extends Exception {
    private double shortage; // how much money is missing

    public InsufficientFundsException(double shortage) {
        super(String.format("Insufficient funds: short by %.2f", shortage));
        this.shortage = shortage;
    }

    public double getShortage() {
        return shortage;
    }
}
