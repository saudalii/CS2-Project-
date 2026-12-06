// Savings account: gets interest every month
public class SavingsAccount extends Account {
    private double interestRate; // yearly rate in percent (3.00 means 3%)

    public SavingsAccount(String accountNumber, String owner, double balance, double interestRate) {
        super(accountNumber, owner, balance);
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        if (interestRate < 0) {
            throw new IllegalArgumentException("Interest rate cannot be negative");
        }
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    // Add one month of interest
    @Override
    public void monthlyUpdate() {
        balance += balance * interestRate / 1200;
    }

    @Override
    public String toString() {
        return "S, " + super.toString() + String.format(", %.2f", interestRate);
    }
}
