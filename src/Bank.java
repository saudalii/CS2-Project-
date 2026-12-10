import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Bank.java
 * Stores all the accounts and reads/writes them to a text file.
 *
 * OWNERS:
 *   Person C (Accounts) -> addAccount, findAccount, displayAccounts, monthlyUpdate, getAccountCount
 *   Person B (Files)    -> readFromFile, writeToFile
 *
 * Only edit the methods in your own section so Git can merge everyone's work.
 * If you need a helper method, add it inside your section.
 */
public class Bank {

    private ArrayList<Account> accounts = new ArrayList<>();

    // ======================= Person C (Accounts) =======================

    /**
     * Adds an account to the list.
     * @throws IllegalArgumentException if an account with the same number already exists
     */
    public void addAccount(Account a) {
        // Two accounts can never share the same account number
        if (findAccount(a.getAccountNumber()) != null) {
            throw new IllegalArgumentException("Account number " + a.getAccountNumber() + " already exists");
        }
        accounts.add(a);
    }

    /** Returns the account with this number, or null if it was not found. */
    public Account findAccount(String accountNumber) {
        for (Account a : accounts) {
            if (a.getAccountNumber().equals(accountNumber)) {
                return a;
            }
        }
        return null; // no account has this number
    }

    /** Displays every account on its own line, followed by the total balance. */
    public void displayAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("There are no accounts");
        }

        double total = 0;
        for (Account a : accounts) {
            System.out.println(a); // uses the subclass toString(), e.g. "S, 1001, Ahmed Ali, 5000.00, 3.00"
            total += a.getBalance();
        }
        System.out.printf("Total balance: %.2f%n", total);
    }

    /**
     * Calls monthlyUpdate() on every account. Savings accounts get interest,
     * checking accounts get a fee: this is polymorphism.
     */
    public void monthlyUpdate() {
        for (Account a : accounts) {
            // The same call runs SavingsAccount.monthlyUpdate() or CheckingAccount.monthlyUpdate()
            a.monthlyUpdate();
        }
    }

    /** Helper (not in the spec): number of accounts, used by menu option 6. */
    public int getAccountCount() {
        return accounts.size();
    }

    // ========================= Person B (Files) =========================

    /**
     * Reads all accounts from the file (one per line), adds them to the list,
     * and returns the number of accounts that were read.
     *
     * If a line is not valid, display "Invalid line: " followed by the line,
     * and continue with the next line. A line is not valid if it:
     *   - does not have five fields
     *   - does not start with S or C
     *   - has a number that cannot be converted to double
     *   - causes an exception when the account is created or added
     *
     * Fields are separated by commas. Trim each field (the file has a space after each comma).
     *
     * @throws FileNotFoundException if the file does not exist
     */
    public int readFromFile(String pathname) throws FileNotFoundException {
        // new Scanner(File) throws FileNotFoundException if the file does not exist
        Scanner fileInput = new Scanner(new File(pathname));
        int count = 0; // number of accounts read successfully

        while (fileInput.hasNextLine()) {
            String line = fileInput.nextLine();

            // Skip empty lines (for example, an extra blank line at the end of the file)
            if (line.trim().isEmpty()) {
                continue;
            }

            try {
                // -1 keeps empty fields at the end, so "S, 1, A, 5, 3," counts as 6 fields
                String[] fields = line.split(",", -1);
                if (fields.length != 5) {
                    throw new IllegalArgumentException("A line must have five fields");
                }

                String type = fields[0].trim();
                String accountNumber = fields[1].trim();
                String owner = fields[2].trim();
                // parseDouble throws NumberFormatException if the text is not a number
                double balance = Double.parseDouble(fields[3].trim());
                double rateOrLimit = Double.parseDouble(fields[4].trim());

                // The fifth field is the interest rate (S) or the overdraft limit (C)
                Account account;
                if (type.equals("S")) {
                    account = new SavingsAccount(accountNumber, owner, balance, rateOrLimit);
                } else if (type.equals("C")) {
                    account = new CheckingAccount(accountNumber, owner, balance, rateOrLimit);
                } else {
                    throw new IllegalArgumentException("Type must be S or C");
                }

                // addAccount throws IllegalArgumentException if the number already exists
                addAccount(account);
                count++;
            } catch (IllegalArgumentException e) {
                // NumberFormatException is a subclass of IllegalArgumentException,
                // so this one catch handles every kind of invalid line
                System.out.println("Invalid line: " + line);
            }
        }

        fileInput.close();
        return count;
    }

    /**
     * Saves all the accounts in the file, one account per line (use toString()).
     * @throws FileNotFoundException if the file cannot be created (e.g. the folder does not exist)
     */
    public void writeToFile(String pathname) throws FileNotFoundException {
        // new PrintWriter throws FileNotFoundException if the file cannot be created
        PrintWriter output = new PrintWriter(pathname);

        // toString() already gives the file format, e.g. "S, 1001, Ahmed Ali, 5000.00, 3.00"
        for (Account account : accounts) {
            output.println(account.toString());
        }

        output.close(); // close the file so everything is actually written
    }
}
