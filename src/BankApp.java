import java.io.FileNotFoundException;
import java.util.Scanner;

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
 * OWNERS:
 *   Person D (Menu)     -> main, displayMenu, option 3 (deposit), option 4 (withdraw)
 *   Person B (Files)    -> option 1 (read file), option 7 (save and exit)
 *   Person C (Accounts) -> option 2 (open account), option 5 (display), option 6 (monthly update)
 *
 * TEAM RULES
 *   - Read ALL keyboard input with input.nextLine(), then convert it with
 *     Integer.parseInt(...) or Double.parseDouble(...).
 *     Mixing nextInt()/nextDouble() with nextLine() makes the program skip inputs.
 *   - Catch NumberFormatException wherever you convert a number:
 *     display an error message and go back to the menu.
 *   - The program must never terminate because of an exception.
 */
public class BankApp {

    // Shared by all the methods below
    private static Scanner input = new Scanner(System.in);
    private static Bank bank = new Bank();

    // ========================= Person D (Menu) =========================

    public static void main(String[] args) {
        // TODO (D): display the menu repeatedly until the user enters 7
        //   1 -> handleReadFile()        (B)
        //   2 -> handleOpenAccount()     (C)
        //   3 -> handleDeposit()         (D)
        //   4 -> handleWithdraw()        (D)
        //   5 -> handleDisplay()         (C)
        //   6 -> handleMonthlyUpdate()   (C)
        //   7 -> handleSaveAndExit()     (B)  stop only if it returns true
    }

    /**
     * Displays the menu and returns the user's choice.
     * If the choice is outside 1 to 7 or not a number, display
     * "Invalid choice. Enter a number from 1 to 7." and display the menu again.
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
    public static int displayMenu() {
        // TODO (D)
        return 0;
    }

    /**
     * Option 3: ask for the account number ("Account was not found" if missing),
     * then the amount. Deposit it and display the new balance.
     * If deposit throws IllegalArgumentException, display its message.
     */
    private static void handleDeposit() {
        // TODO (D)
    }

    /**
     * Option 4: ask for the account number ("Account was not found" if missing),
     * then the amount. Withdraw it and display the new balance.
     * Catch any exception and display its message, e.g. "Insufficient funds: short by 750.00"
     */
    private static void handleWithdraw() {
        // TODO (D)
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
     */
    private static void handleOpenAccount() {
        // TODO (C)
    }

    /** Option 5: display all the accounts and the total balance. */
    private static void handleDisplay() {
        // TODO (C)
    }

    /**
     * Option 6: apply the monthly update to all accounts and display a message,
     * e.g. "Monthly update was applied to 5 accounts"
     */
    private static void handleMonthlyUpdate() {
        // TODO (C)
    }
}
