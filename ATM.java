import java.util.*;

// Bank Account Class
class BankAccount {
    private double balance;
    private ArrayList<String> history = new ArrayList<>();

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        history.add("Deposited: " + amount);
    }

    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            history.add("Withdrawn: " + amount);
            return true;
        } else {
            return false;
        }
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            System.out.println("Transaction History:");
            for (String h : history) {
                System.out.println(h);
            }
        }
    }

    public void miniStatement() {
    if (history.isEmpty()) {
        System.out.println("No transactions yet.");
    } else {
        System.out.println("Mini Statement (All Transactions):");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }

}
}

// ATM Class
public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount(1000);

        int correctPin = 1234;
        int attempts = 3;
        int enteredPin;

        // PIN Authentication
        while (attempts > 0) {
            System.out.print("Enter ATM PIN: ");
            enteredPin = sc.nextInt();

            if (enteredPin == correctPin) {
                System.out.println("✅ Access Granted\n");
                break;
            } else {
                attempts--;
                System.out.println("❌ Wrong PIN! Attempts left: " + attempts);
            }
        }

        if (attempts == 0) {
            System.out.println("🚫 Card Blocked!");
            return;
        }

        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Mini Statement");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    double bal = account.getBalance();
                    System.out.println("💰 Balance: " + bal);

                    if (bal < 500) {
                        System.out.println("⚠ Low Balance Alert!");
                    }
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();

                    if (dep > 0) {
                        account.deposit(dep);
                        System.out.println("✅ Deposit Successful!");
                    } else {
                        System.out.println("❌ Invalid amount!");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdraw amount: ");
                    double wd = sc.nextDouble();

                    if (wd <= 0) {
                        System.out.println("❌ Invalid amount!");
                    } else if (account.withdraw(wd)) {
                        System.out.println("✅ Withdrawal Successful!");
                    } else {
                        System.out.println("❌ Insufficient Balance!");
                    }
                    break;

                case 4:
                    account.showHistory();
                    break;

                case 5:
                    account.miniStatement();
                    break;

                case 6:
                    System.out.println("Thank you for using ATM 😊");
                    break;

                default:
                    System.out.println("❌ Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
