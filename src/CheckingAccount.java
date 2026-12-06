// Checking account: the balance can go below zero up to the overdraft limit
public class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, String owner, double balance, double overdraftLimit) {
        super(accountNumber, owner, balance);
        if (overdraftLimit < 0) {
            throw new IllegalArgumentException("Overdraft limit cannot be negative");
        }
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    // Allowed if amount is not more than balance + overdraft limit
    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > balance + overdraftLimit) {
            throw new InsufficientFundsException(amount - (balance + overdraftLimit));
        }
        balance -= amount;
    }

    // Charge a fee of 10.00 only if the balance is negative
    @Override
    public void monthlyUpdate() {
        if (balance < 0) {
            balance -= 10.00;
        }
    }

    @Override
    public String toString() {
        return "C, " + super.toString() + String.format(", %.2f", overdraftLimit);
    }
}
