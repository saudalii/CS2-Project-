// Base class for all accounts (abstract, so we cannot create an Account directly)
public abstract class Account {
    protected String accountNumber;
    protected String owner;
    protected double balance;

    public Account(String accountNumber, String owner, double balance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    // Add money to the balance
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        balance += amount;
    }

    // Take money from the balance
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > balance) {
            throw new InsufficientFundsException(amount - balance);
        }
        balance -= amount;
    }

    // Each subclass writes its own version
    public abstract void monthlyUpdate();

    @Override
    public String toString() {
        return String.format("%s, %s, %.2f", accountNumber, owner, balance);
    }
}
