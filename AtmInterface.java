import java.util.*;
class Account {
    String userId;
    String userPin;
    double balance;
    ArrayList<String> history;
    Account(String id, String pin, double initialBalance) {
        userId = id;
        userPin = pin;
        balance = initialBalance;
        history = new ArrayList<String>();
    }
    boolean checkLogin(String id, String pin) {
        return userId.equals(id) && userPin.equals(pin);
    }
    void addHistory(String entry) {
        history.add(entry);
    }
    void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            System.out.println("Transaction History");
            for (String h : history) {
                System.out.println(h);
            }
            System.out.println("--------------------------------");
        }
    }
    void deposit(double amount) {
        balance += amount;
        addHistory("Deposited: " + amount + " | Balance: " + balance);
    }
    boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            addHistory("Withdrew: " + amount + " | Balance: " + balance);
            return true;
        } else {
            System.out.println("Insufficient balance.");
            return false;
        }
    }
    boolean transfer(Account other, double amount) {
        if (amount <= balance) {
            balance -= amount;
            other.balance += amount;
            addHistory("Transferred: " + amount + " to " + other.userId +
                       " | Balance: " + balance);
            other.addHistory("Received: " + amount + " from " + userId +
                             " | Balance: " + other.balance);
            return true;
        } else {
            System.out.println("Insufficient balance for transfer.");
            return false;
        }
    }
}
public class AtmInterface {
    Scanner sc = new Scanner(System.in);
    Account mainAccount;
    Account secondAccount;   
    public static void main(String[] args) {
        AtmInterface atm = new AtmInterface();
        atm.start();
    }
    AtmInterface() {
        mainAccount = new Account("user123", "1234", 5000);
        secondAccount = new Account("user456", "4567", 3000);
    }
    void start() {
        System.out.println("ATM INTERFACE");
        if (!login()) {
            System.out.println("Too many failed attempts. Exiting.");
            return;
        }
        int choice = 0;
        while (choice != 5) {
            System.out.println("\n1. Transactions History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            if (choice == 1) {
                mainAccount.showHistory();
            } else if (choice == 2) {
                doWithdraw();
            } else if (choice == 3) {
                doDeposit();
            } else if (choice == 4) {
                doTransfer();
            } else if (choice == 5) {
                System.out.println("Thank you for using the ATM.");
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
    boolean login() {
        int attempts = 0;
        sc.nextLine(); 
        while (attempts < 3) {
            System.out.print("Enter User ID: ");
            String id = sc.nextLine();
            System.out.print("Enter PIN: ");
            String pin = sc.nextLine();
            if (mainAccount.checkLogin(id, pin)) {
                System.out.println("Login successful.");
                return true;
            } else {
                System.out.println("Wrong ID or PIN. Try again.");
                attempts++;
            }
        }
        return false;
    }
    void doWithdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amt = sc.nextDouble();
        if (amt <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }
        boolean ok = mainAccount.withdraw(amt);
        if (ok) {
            System.out.println("Withdrawal successful. Current balance: " + mainAccount.balance);
        }
    }
    void doDeposit() {
        System.out.print("Enter amount to deposit: ");
        double amt = sc.nextDouble();
        if (amt <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }
        mainAccount.deposit(amt);
        System.out.println("Deposit successful. Current balance: " + mainAccount.balance);
    }
    void doTransfer() {
        System.out.println("Transfer will go to demo account: " + secondAccount.userId);
        System.out.print("Enter amount to transfer: ");
        double amt = sc.nextDouble();
        if (amt <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }
        boolean ok = mainAccount.transfer(secondAccount, amt);
        if (ok) {
            System.out.println("Transfer successful. Your balance: " + mainAccount.balance);
        }
    }
}

