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
        // TODO (C)
    }

    /** Returns the account with this number, or null if it was not found. */
    public Account findAccount(String accountNumber) {
        // TODO (C)
        return null;
    }

    /** Displays every account on its own line, followed by the total balance. */
    public void displayAccounts() {
        // TODO (C)
    }

    /**
     * Calls monthlyUpdate() on every account. Savings accounts get interest,
     * checking accounts get a fee: this is polymorphism.
     */
    public void monthlyUpdate() {
        // TODO (C)
    }

    /** Helper (not in the spec): number of accounts, used by menu option 6. */
    public int getAccountCount() {
        // TODO (C)
        return 0;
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
        // TODO (B)
        return 0;
    }

    /**
     * Saves all the accounts in the file, one account per line (use toString()).
     * @throws FileNotFoundException if the file cannot be created (e.g. the folder does not exist)
     */
    public void writeToFile(String pathname) throws FileNotFoundException {
        // TODO (B)
    }
}
