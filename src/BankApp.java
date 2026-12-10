/*
 * Computer Science II Programming Project - Fall 2026
 * Bank Account Management System
 *
 * Group members:
 *   Name: ______________________   ID: __________
 *   Name: ______________________   ID: __________
 *   Name: ______________________   ID: __________
 *   Name: ______________________   ID: __________
 *
 * BankApp contains the main method. It displays a menu repeatedly and lets the
 * user read accounts from a file, open accounts, deposit, withdraw, display all
 * accounts, apply the monthly update, and save all accounts to a file.
 * All keyboard input is read with nextLine() and converted with Integer.parseInt
 * or Double.parseDouble, and every exception is caught, so the program never
 * terminates because of an exception.
 */

import java.io.FileNotFoundException;
import java.util.Scanner;

public class BankApp {

    // Shared by all the methods below
    private static Scanner input = new Scanner(System.in);
    private static Bank bank = new Bank();

    // ========================= Person D (Menu) =========================

    public static void main(String[] args) {
        // Always use English number formatting (5000.00), even on a laptop set to
        // Arabic or European number settings, so the output and the file format stay correct
        java.util.Locale.setDefault(java.util.Locale.US);

        // Controls whether the main program loop continues running
        boolean running = true;

        // Keep showing the menu and handling actions until the user chooses to save and exit
        while (running) {
            // Print the menu, read the user's input, and return their numeric choice
            int choice = displayMenu();

            // Reject numbers outside 1-7 (and -1, which represents non-numeric input)
            if (choice < 1 || choice > 7) {
                System.out.println("Invalid choice. Enter a number from 1 to 7.");
                continue;
            }

            try {
                // Route the valid menu choice (1-7) to the corresponding action handler
                switch (choice) {
                    case 1:
                        // Read accounts from a text file into the bank
                        handleReadFile();
                        break;
                    case 2:
                        // Prompt for account details and open a new Savings or Checking account
                        handleOpenAccount();
                        break;
                    case 3:
                        // Find an account and deposit money into it
                        handleDeposit();
                        break;
                    case 4:
                        // Find an account and withdraw money from it
                        handleWithdraw();
                        break;
                    case 5:
                        // Print all accounts and the total balance across the bank
                        handleDisplay();
                        break;
                    case 6:
                        // Apply monthly interest or overdraft fees across all accounts
                        handleMonthlyUpdate();
                        break;
                    case 7:
                        // Save accounts to a file; only stop the loop if saving succeeds
                        if (handleSaveAndExit()) {
                            running = false;
                        }
                        break;
                }
            } catch (NumberFormatException e) {
                // Catch invalid numeric input inside handlers so the program does not crash
                System.out.println("Invalid number input. Please try again.");
            } catch (IllegalArgumentException | InsufficientFundsException e) {
                // Display validation or withdrawal error messages without terminating the app
                System.out.println(e.getMessage());
            } catch (Exception e) {
                // Safety net for any other unexpected exception during execution
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    /**
     * Displays the menu and returns the user's choice.
     * Returns -1 if the user did not type a number. main() then displays
     * "Invalid choice. Enter a number from 1 to 7." for anything outside 1 to 7
     * and displays the menu again.
     *
     *   Bank Account Management System
     *   ------------------------------
     *   1. Read accounts from file
     *   2. Open a new account
     *   3. Deposit money
     *   4. Withdraw money
     *   5. Display all accounts
     *   6. Apply monthly update
     *   7. Save to file and exit
     *   ------------------------------
     *   Enter your choice (1 to 7):
     */
    private static int displayMenu() {
        // Print the menu header and options 1 through 7
        System.out.println("Bank Account Management System");
        System.out.println("------------------------------");
        System.out.println("1. Read accounts from file");
        System.out.println("2. Open a new account");
        System.out.println("3. Deposit money");
        System.out.println("4. Withdraw money");
        System.out.println("5. Display all accounts");
        System.out.println("6. Apply monthly update");
        System.out.println("7. Save to file and exit");
        System.out.println("------------------------------");
        System.out.print("Enter your choice (1 to 7): ");

        // Read the full line and trim whitespace to avoid Scanner newline issues
        String line = input.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Option 3: ask for the account number ("Account was not found" if missing),
     * then the amount. Deposit it and display the new balance.
     *
     * Errors are caught in main():
     *   - "abc" as the amount -> NumberFormatException -> "Invalid number input"
     *   - zero or negative    -> IllegalArgumentException -> "Amount must be positive"
     */
    private static void handleDeposit() {
        System.out.print("Enter the account number: ");
        String accountNumber = input.nextLine().trim();

        Account account = bank.findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account was not found");
            return; // back to the menu
        }

        System.out.print("Enter the amount to deposit: ");
        double amount = Double.parseDouble(input.nextLine().trim());

        account.deposit(amount);
        System.out.printf("New balance: %.2f%n", account.getBalance());
    }

    /**
     * Option 4: ask for the account number ("Account was not found" if missing),
     * then the amount. Withdraw it and display the new balance.
     *
     * Errors are caught in main(), which displays their message:
     *   - "abc" as the amount     -> NumberFormatException
     *   - zero or negative        -> IllegalArgumentException ("Amount must be positive")
     *   - not enough money        -> InsufficientFundsException ("Insufficient funds: short by 750.00")
     */
    private static void handleWithdraw() throws InsufficientFundsException {
        System.out.print("Enter the account number: ");
        String accountNumber = input.nextLine().trim();

        Account account = bank.findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account was not found");
            return; // back to the menu
        }

        System.out.print("Enter the amount to withdraw: ");
        double amount = Double.parseDouble(input.nextLine().trim());

        // Polymorphism: a CheckingAccount uses its own withdraw() that allows the overdraft
        account.withdraw(amount);
        System.out.printf("New balance: %.2f%n", account.getBalance());
    }

    // ========================= Person B (Files) =========================

    /**
     * Option 1: ask "Enter the pathname of the file to read: ",
     * read the accounts, and display how many were read.
     * If the file does not exist, display e.g. "File not found: src/accounts.txt"
     */
    private static void handleReadFile() {
        System.out.print("Enter the pathname of the file to read: ");
        String pathname = input.nextLine().trim();

        try {
            int count = bank.readFromFile(pathname);
            System.out.println(count + " accounts were read from " + pathname);
        } catch (FileNotFoundException e) {
            // The file does not exist: show an error, then the menu is displayed again
            System.out.println("File not found: " + pathname);
        }
    }

    /**
     * Option 7: ask for the pathname and save all the accounts.
     * Returns true if saved (the program ends),
     * false if the file cannot be created (display an error, show the menu again).
     */
    private static boolean handleSaveAndExit() {
        System.out.print("Enter the pathname of the file to save: ");
        String pathname = input.nextLine().trim();

        try {
            bank.writeToFile(pathname);
            System.out.println("All accounts were saved to " + pathname + ". Goodbye!");
            return true; // saved, so the program can end
        } catch (FileNotFoundException e) {
            // For example, the folder does not exist: stay in the program
            System.out.println("Error: the file " + pathname + " cannot be created");
            return false;
        }
    }

    // ======================= Person C (Accounts) =======================

    /**
     * Option 2: ask for type (S or C, accept s and c), account number, owner name,
     * initial balance, then interest rate (S) or overdraft limit (C).
     * Create the account and add it to the bank.
     * Display an error if the type is not S or C, the number already exists,
     * or the initial balance is negative (check the balance HERE, not in CheckingAccount).
     *
     * Errors are caught in main():
     *   - "abc" for a number          -> NumberFormatException -> "Invalid number input"
     *   - negative rate or limit       -> IllegalArgumentException from the constructor
     */
    private static void handleOpenAccount() {
        System.out.print("Enter the account type (S or C): ");
        String type = input.nextLine().trim().toUpperCase(); // accept s and c too
        if (!type.equals("S") && !type.equals("C")) {
            System.out.println("Invalid account type. Enter S or C.");
            return;
        }

        System.out.print("Enter the account number: ");
        String accountNumber = input.nextLine().trim();
        // A comma would break the file format, because fields are separated by commas
        if (accountNumber.isEmpty() || accountNumber.contains(",")) {
            System.out.println("Invalid account number");
            return;
        }
        if (bank.findAccount(accountNumber) != null) {
            System.out.println("Account number " + accountNumber + " already exists");
            return;
        }

        System.out.print("Enter the owner name: ");
        String owner = input.nextLine().trim();
        if (owner.isEmpty() || owner.contains(",")) {
            System.out.println("Invalid owner name");
            return;
        }

        System.out.print("Enter the initial balance: ");
        double balance = Double.parseDouble(input.nextLine().trim());
        // Checked here for both types: a checking account may go negative later, but not start negative
        if (balance < 0) {
            System.out.println("Initial balance cannot be negative");
            return;
        }

        Account account;
        if (type.equals("S")) {
            System.out.print("Enter the interest rate (for example 3.00 for 3%): ");
            double interestRate = Double.parseDouble(input.nextLine().trim());
            account = new SavingsAccount(accountNumber, owner, balance, interestRate);
        } else {
            System.out.print("Enter the overdraft limit: ");
            double overdraftLimit = Double.parseDouble(input.nextLine().trim());
            account = new CheckingAccount(accountNumber, owner, balance, overdraftLimit);
        }

        bank.addAccount(account);
        System.out.println("Account " + accountNumber + " was opened for " + owner);
    }

    /** Option 5: display all the accounts and the total balance. */
    private static void handleDisplay() {
        bank.displayAccounts();
    }

    /**
     * Option 6: apply the monthly update to all accounts and display a message,
     * e.g. "Monthly update was applied to 5 accounts"
     */
    private static void handleMonthlyUpdate() {
        bank.monthlyUpdate(); // interest for savings, fee for negative checking (polymorphism)
        System.out.println("Monthly update was applied to " + bank.getAccountCount() + " accounts");
    }
}
