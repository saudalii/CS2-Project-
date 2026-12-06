# CS II Project: Bank Account Management System

**Due:** Thursday, 10 December 2026. One person uploads one zip with the six `.java` files on Blackboard.

The code is in `src/`. Every method has a `// TODO (A)`, `(B)`, `(C)` or `(D)` tag. Search for your letter.

## Who does what

| Person | Part | What you write | Grading points |
|---|---|---|---|
| **A** | Account classes | `Account`, `InsufficientFundsException`, `SavingsAccount`, `CheckingAccount` | 6 |
| **B** | Files | `Bank.readFromFile`, `Bank.writeToFile`, menu options 1 and 7 | 4 |
| **C** | Accounts | `Bank.addAccount`, `findAccount`, `displayAccounts`, `monthlyUpdate`, menu options 2, 5, 6 | 3.5 |
| **D** | Menu and money | `BankApp.main`, `displayMenu`, menu options 3 and 4, names/IDs comment | 4.5 |

Everyone: comment your own code (2 points for the whole group).

Your branch is already created. Work only on it:

| Branch | Person |
|---|---|
| `account-classes` | A |
| `files` | B |
| `accounts` | C |
| `menu` | D |

Your task list is in the **Issues** tab.

## Deadlines

- **Mon 7 Dec:** A merges the account classes. Everyone needs them to test.
- **Tue 8 Dec:** B, C and D merge their parts.
- **Wed 9 Dec:** everyone runs the full program and tests it. Fix bugs.
- **Thu 10 Dec:** D fills in names and IDs at the top of `BankApp.java`. One person zips the six `.java` files and uploads.

## Team rules

1. **Only edit the methods tagged with your letter.** Need a helper method? Add it inside your own section. This is what stops merge conflicts.
2. **Read all keyboard input with `input.nextLine()`**, then convert with `Integer.parseInt(...)` or `Double.parseDouble(...)`. Mixing `nextInt()` with `nextLine()` makes the program skip inputs.
3. **Catch `NumberFormatException`** wherever you convert a number. The program must never crash.
4. **When testing option 7, save to `output.txt`.** Git ignores it, so `src/accounts.txt` stays unchanged.

## Watch out (these cross between people)

- **A and C:** `CheckingAccount` must accept a negative balance. Account 2002 in `accounts.txt` is -150.00 and that line is valid. Only menu option 2 rejects a negative starting balance.
- **A and B:** `toString()` is also the file format: `S, 1001, Ahmed Ali, 5000.00, 3.00`. `readFromFile` splits each line on `,` and trims every field.
- **A and D:** `InsufficientFundsException` is checked. `withdraw` declares `throws InsufficientFundsException` and option 4 catches it.

## How to use GitHub (first time)

### One-time setup

1. Accept the collaborator invite (check your email or github.com/notifications).
2. Install [GitHub Desktop](https://desktop.github.com) (easiest) or Git.
3. Clone this repo: GitHub Desktop → **File → Clone repository**, or `git clone <repo URL>`.
4. Open the folder in your IDE. The code is in `src/`.
   - **IntelliJ:** Open the folder, right-click `src` → Mark Directory as → Sources Root.
   - **Eclipse:** File → New → Java Project, untick "Use default location", choose the repo folder.
   - **VS Code:** Open the folder (with the Java Extension Pack installed).

5. Run this once (it stops Git from asking how to merge when you pull):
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

In GitHub Desktop: pick your branch under **Current branch**, then **Branch → Update from main**, then **Commit** and **Push origin**.

When your part is done, open GitHub and click **Compare & pull request** → **Create pull request**. Someone else must approve it before it can be merged.

**`main` is protected.** You can't push to it directly. Everything goes through a pull request.

### If you get a merge conflict

Git marks the clashing lines between `<<<<<<<` and `>>>>>>>`. Keep the correct code, delete the marker lines, then commit. If you're unsure, ask in the group before merging.

## Submitting

Zip only these six files from `src/`: `Account.java`, `InsufficientFundsException.java`, `SavingsAccount.java`, `CheckingAccount.java`, `Bank.java`, `BankApp.java`. Make sure it compiles and runs first.
