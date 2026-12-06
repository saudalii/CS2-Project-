# CS II Programming Project: Bank Account Management System

A Java console program for managing bank accounts. Users can open accounts, deposit and withdraw money, apply a monthly update to every account, and read and save all accounts in a text file. The project practises **inheritance, polymorphism, abstract classes, exception handling and file I/O**.

| | |
|---|---|
| **Due** | Thursday 10 December 2026 |
| **Points** | 20 |
| **Group** | 4 students (names and IDs go at the top of `BankApp.java`) |
| **Submit** | One person uploads **one zip** with the six `.java` files on Blackboard |
| **Tasks** | See the [Issues](https://github.com/saudalii/CS2-Project-/issues) tab, one issue per person |

**Contents:** [Team](#team-who-does-what) · [Timeline](#timeline) · [The program](#the-program) · [Classes](#classes) · [Requirements](#requirements) · [File format](#file-format) · [Exact messages](#exact-messages) · [Grading](#grading) · [Team rules](#team-rules) · [How to run](#how-to-run) · [Using GitHub](#using-github) · [Submitting](#submitting)

---

## Team: who does what

Every method in `src/` has a `// TODO (A)`, `(B)`, `(C)` or `(D)` tag. Search for your letter.

| Person | Part | What you write | Branch | Issue | Points |
|---|---|---|---|---|---|
| **A** | Account classes | `Account`, `InsufficientFundsException`, `SavingsAccount`, `CheckingAccount` | `account-classes` | [#1](https://github.com/saudalii/CS2-Project-/issues/1) | 6 |
| **B** | Files | `Bank.readFromFile`, `Bank.writeToFile`, menu options 1 and 7 | `files` | [#2](https://github.com/saudalii/CS2-Project-/issues/2) | 4 |
| **C** | Accounts | `Bank.addAccount`, `findAccount`, `displayAccounts`, `monthlyUpdate`, menu options 2, 5 and 6 | `accounts` | [#3](https://github.com/saudalii/CS2-Project-/issues/3) | 3.5 |
| **D** | Menu and money | `BankApp.main`, `displayMenu`, menu options 3 and 4, names/IDs comment | `menu` | [#4](https://github.com/saudalii/CS2-Project-/issues/4) | 4.5 |

Everyone comments their own code (2 points for the whole group). The final test and upload is [#5](https://github.com/saudalii/CS2-Project-/issues/5).

## Timeline

| Day | What |
|---|---|
| **Mon 7 Dec** | A merges the account classes. Everyone needs them to test. |
| **Tue 8 Dec** | B, C and D merge their parts. |
| **Wed 9 Dec** | Everyone tests the full program on `main` ([#5](https://github.com/saudalii/CS2-Project-/issues/5)) and fixes bugs. |
| **Thu 10 Dec** | D fills in names and IDs. One person zips and uploads. |

---

## The program

The menu repeats until the user enters 7:

```
Bank Account Management System
------------------------------
1. Read accounts from file
2. Open a new account
3. Deposit money
4. Withdraw money
5. Display all accounts
6. Apply monthly update
7. Save to file and exit
------------------------------
Enter your choice (1 to 7):
```

| Option | What happens | Owner |
|---|---|---|
| **1** | Ask for a pathname (e.g. `src/accounts.txt`), read the accounts, show how many were read. Missing file → error such as `File not found: src/accounts.txt`, then the menu again. | B |
| **2** | Ask for type (S or C, also accept `s` and `c`), account number, owner name, initial balance, then interest rate (S) or overdraft limit (C). Create the account and add it. Error if the type isn't S or C, the number already exists, or the initial balance is negative. | C |
| **3** | Ask for the account number (`Account was not found` if missing), then the amount. Deposit it and show the new balance. If `deposit` throws `IllegalArgumentException`, show its message. | D |
| **4** | Ask for the account number (`Account was not found` if missing), then the amount. Withdraw it and show the new balance. If `withdraw` throws, show its message, e.g. `Insufficient funds: short by 750.00`. | D |
| **5** | Show all accounts and the total balance. | C |
| **6** | Apply the monthly update to all accounts and show e.g. `Monthly update was applied to 5 accounts`. | C |
| **7** | Ask for a pathname, save all accounts, end the program. If the file can't be created (e.g. the folder doesn't exist), show an error and show the menu again. | B |

Anything outside 1 to 7, or not a number, shows `Invalid choice. Enter a number from 1 to 7.` and the menu again (D).

Whenever the user types something that isn't a valid number (e.g. `abc` for an amount), catch the exception, show an error, and go back to the menu. **The program must never end because of an exception.**

---

## Classes

Six classes, each in its own file in `src/`. No packages.

```
src/
├── Account.java                    abstract base class                  (A)
├── InsufficientFundsException.java checked exception                    (A)
├── SavingsAccount.java             earns monthly interest               (A)
├── CheckingAccount.java            overdraft and monthly fee            (A)
├── Bank.java                       list of accounts and file I/O        (B, C)
├── BankApp.java                    main method and menu                 (B, C, D)
└── accounts.txt                    sample data
```

```mermaid
classDiagram
    class Account {
        <<abstract>>
        -String accountNumber
        -String owner
        #double balance
        +getAccountNumber() String
        +getOwner() String
        +getBalance() double
        +deposit(double amount)
        +withdraw(double amount)
        +monthlyUpdate()*
        +toString() String
    }
    class SavingsAccount {
        -double interestRate
        +monthlyUpdate()
        +toString() String
    }
    class CheckingAccount {
        -double overdraftLimit
        +withdraw(double amount)
        +monthlyUpdate()
        +toString() String
    }
    class InsufficientFundsException {
        -double shortage
        +getShortage() double
    }
    class Bank {
        -ArrayList~Account~ accounts
        +addAccount(Account a)
        +findAccount(String accountNumber) Account
        +displayAccounts()
        +monthlyUpdate()
        +getAccountCount() int
        +readFromFile(String pathname) int
        +writeToFile(String pathname)
    }
    class BankApp {
        +main()$
        +displayMenu()$ int
    }
    Account <|-- SavingsAccount
    Account <|-- CheckingAccount
    Exception <|-- InsufficientFundsException
    Bank "1" o-- "*" Account
    BankApp --> Bank
    Account ..> InsufficientFundsException : throws
```

---

## Requirements

### `Account` (abstract), A
- Fields: `String accountNumber`, `String owner`, `double balance`.
- Constructor that sets all three. Getters `getAccountNumber()`, `getOwner()`, `getBalance()`.
- `deposit(double amount)` adds to the balance. Zero or negative → `IllegalArgumentException("Amount must be positive")`.
- `withdraw(double amount)` subtracts from the balance. Zero or negative → `IllegalArgumentException`. More than the balance → `InsufficientFundsException`.
- `monthlyUpdate()` is abstract. Each subclass applies its own interest or fee.
- `toString()` returns number, owner and balance separated by commas, balance with 2 decimals: `1001, Ahmed Ali, 5000.00`.

### `InsufficientFundsException`, A
- Extends `Exception`, so it's **checked**. Every method that calls `withdraw` must catch it or declare `throws`.
- Constructor takes the **shortage** (the missing amount) and passes `Insufficient funds: short by X` to `super`, X with 2 decimals.
- `getShortage()`.

### `SavingsAccount extends Account`, A
- `double interestRate`: annual rate in percent (3.00 means 3%).
- Constructor throws `IllegalArgumentException` if the balance or the interest rate is negative.
- `monthlyUpdate()` adds one month of interest: `balance * interestRate / 1200`.
- `toString()` → `S, ` + `super.toString()` + `, ` + rate with 2 decimals: `S, 1001, Ahmed Ali, 5000.00, 3.00`.

### `CheckingAccount extends Account`, A
- `double overdraftLimit`: the balance may go down to `-overdraftLimit`.
- Constructor throws `IllegalArgumentException` if the overdraft limit is negative. **A negative balance is allowed.**
- Overrides `withdraw`: allowed if the amount isn't greater than `balance + overdraftLimit`. Otherwise `InsufficientFundsException`.
- `monthlyUpdate()` deducts a **10.00 fee only if the balance is negative**.
- `toString()` → `C, ` + `super.toString()` + `, ` + limit with 2 decimals: `C, 2001, Sara Omar, 1200.50, 500.00`.

### `Bank`, B and C
- `ArrayList<Account> accounts` holds every account.
- `addAccount(Account a)` (C): `IllegalArgumentException` if the account number already exists.
- `findAccount(String accountNumber)` (C): returns the account, or `null`.
- `displayAccounts()` (C): one account per line, then the total balance of all accounts.
- `monthlyUpdate()` (C): calls `monthlyUpdate()` on every account. The same call adds interest to savings and charges a fee to checking. **This is polymorphism.**
- `getAccountCount()` (C): helper, not in the spec. Used by option 6.
- `readFromFile(String pathname)` (B): reads one account per line, adds them, returns the number read. Missing file → `FileNotFoundException`. Bad lines are skipped (see [File format](#file-format)).
- `writeToFile(String pathname)` (B): saves every account, one per line.

### `BankApp`, B, C and D
- Has `main` and `displayMenu()`, which displays the menu and returns the choice (D).
- Each menu option has its own method so three people can work in the same file without conflicts:

| Method | Option | Owner |
|---|---|---|
| `handleReadFile()` | 1 | B |
| `handleOpenAccount()` | 2 | C |
| `handleDeposit()` | 3 | D |
| `handleWithdraw()` | 4 | D |
| `handleDisplay()` | 5 | C |
| `handleMonthlyUpdate()` | 6 | C |
| `handleSaveAndExit()` returns `true` if saved | 7 | B |

---

## File format

One account per line, fields separated by commas. This is exactly what `toString()` produces, so the same format is used for reading and saving.

```
type, accountNumber, owner, balance, interestRate or overdraftLimit
```

`src/accounts.txt`:

```
S, 1001, Ahmed Ali, 5000.00, 3.00
C, 2001, Sara Omar, 1200.50, 500.00
S, 1002, Fatimah Saleh, 15250.75, 2.50
C, 2002, Khalid Nasser, -150.00, 300.00
C, 2003, Noura Hassan, 820.00, 1000.00
```

When reading, split on `,` and **trim every field** (there's a space after each comma, and the file has Windows line endings).

A line is **invalid** if it:
- doesn't have five fields
- doesn't start with S or C
- has a number that can't be converted to `double`
- causes an exception when the account is created or added (e.g. a duplicate number or a negative savings balance)

For an invalid line, print `Invalid line: ` followed by the line, then keep reading.

---

## Exact messages

The grader looks for these, so copy them exactly.

| Message | Where |
|---|---|
| `Amount must be positive` | `Account.deposit` |
| `Insufficient funds: short by 750.00` | `InsufficientFundsException` (2 decimals) |
| `Invalid line: <the line>` | `Bank.readFromFile` |
| `Invalid choice. Enter a number from 1 to 7.` | `displayMenu` |
| `Account was not found` | options 3 and 4 |
| `File not found: src/accounts.txt` (example) | option 1 |
| `Monthly update was applied to 5 accounts` (example) | option 6 |

---

## Grading

| Criterion | Points | Owner |
|---|---|---|
| Program is well written, organized and documented with comments | 2 | Everyone |
| `Account`, `SavingsAccount` and `CheckingAccount` classes | 4 | A |
| `InsufficientFundsException`: defined, thrown and caught | 2 | A (D catches it) |
| Displaying the menu repeatedly and detecting wrong choices | 2 | D |
| Reading all accounts from file and handling invalid lines | 2.5 | B |
| Opening a new account | 1.5 | C |
| Depositing money | 1 | D |
| Withdrawing money | 1.5 | D |
| Displaying all accounts and the total balance | 1 | C |
| Applying the monthly update to all accounts | 1 | C |
| Saving to file and terminating the program | 1.5 | B |
| **Total** | **20** | |

Late submissions lose points. **If the code doesn't compile or run, we lose all correctness points.** The instructor won't fix it.

---

## Team rules

1. **Only edit the methods tagged with your letter.** Need a helper method? Add it inside your own section. This is what prevents merge conflicts.
2. **Read all keyboard input with `input.nextLine()`**, then convert with `Integer.parseInt(...)` or `Double.parseDouble(...)`. Mixing `nextInt()` with `nextLine()` makes the program skip inputs.
3. **Catch `NumberFormatException`** wherever you convert a number. The program must never crash.
4. **When testing option 7, save to `output.txt`.** Git ignores it, so `src/accounts.txt` stays unchanged.
5. **Never push straight to `main`.** Everything goes through a pull request that someone else approves.

### Watch out (these cross between people)

- **A and C:** `CheckingAccount` must accept a negative balance. Account 2002 in `accounts.txt` is -150.00 and it's a valid line. Only menu option 2 rejects a negative starting balance.
- **A and B:** `toString()` is also the file format. `readFromFile` must read exactly what the account classes write.
- **A and D:** `InsufficientFundsException` is checked. `withdraw` declares `throws InsufficientFundsException` (in `CheckingAccount` too) and option 4 catches it.

---

## How to run

From the repo folder (so that `src/accounts.txt` is the right path):

```
javac -d out src/*.java
java -cp out BankApp
```

Then choose option 1 and type `src/accounts.txt`.

**In an IDE:**
- **IntelliJ:** Open the folder, right-click `src` → Mark Directory as → Sources Root, run `BankApp`.
- **Eclipse:** File → New → Java Project, untick "Use default location", choose the repo folder, run `BankApp`.
- **VS Code:** Open the folder (with the Java Extension Pack installed), run `BankApp`.

---

## Using GitHub

### One-time setup

1. Accept the collaborator invite (check your email or github.com/notifications).
2. Install [GitHub Desktop](https://desktop.github.com) (easiest) or Git.
3. Clone this repo: GitHub Desktop → **File → Clone repository**, or `git clone https://github.com/saudalii/CS2-Project-.git`.
4. Open the folder in your IDE (see [How to run](#how-to-run)).
5. Run this once so Git doesn't ask how to merge when you pull:
   `git config --global pull.rebase false`

### Every time you work

```
git checkout files          # switch to YOUR branch (A: account-classes, B: files, C: accounts, D: menu)
git pull origin main        # bring in everyone's merged work
# ... write code, make sure it compiles and runs ...
git add .
git commit -m "Finish readFromFile"
git push
```

In GitHub Desktop: choose your branch under **Current branch**, then **Branch → Update from main**, then **Commit** and **Push origin**.

### When your part is done

1. On GitHub, click **Compare & pull request** → **Create pull request**. Fill in the checklist.
2. Someone else reviews it and clicks **Merge**.
3. Tick off your boxes in your issue.

### If you get a merge conflict

Git marks the clashing lines between `<<<<<<<` and `>>>>>>>`. Keep the correct code, delete the marker lines, then commit. If you're unsure, ask in the group before merging.

---

## Submitting

1. Pull the latest `main`, compile and run once more.
2. Check the names and IDs at the top of `BankApp.java`.
3. Zip **only** these six files from `src/`: `Account.java`, `InsufficientFundsException.java`, `SavingsAccount.java`, `CheckingAccount.java`, `Bank.java`, `BankApp.java`.
4. **One person** uploads the zip on Blackboard by Thursday 10 December.
