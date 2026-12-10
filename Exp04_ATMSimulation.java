import java.util.InputMismatchException;
import java.util.Scanner;

// Checked custom exception
class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String msg) {
        super(msg);
    }
}

class Account {
    private double balance;
    private boolean performedTransaction;
    private static int transactionUsersCount = 0;

    static {
        System.out.println("=== Welcome to ATM ===");
    }

    Account(double initialBalance) {
        this.balance = initialBalance;
        this.performedTransaction = false;
    }

    private void recordTransactionUser() {
        if (!performedTransaction) {
            performedTransaction = true;
            transactionUsersCount++;
        }
    }

    void deposit(double amount) {
        if (amount <= 0) {
            // Unchecked exception
            throw new IllegalArgumentException("Invalid deposit amount! Must be greater than 0.");
        }
        balance += amount;
        recordTransactionUser();
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            // Unchecked exception
            throw new IllegalArgumentException("Invalid withdrawal amount! Must be greater than 0.");
        }
        if (amount > balance) {
            // Checked custom exception
            throw new InsufficientBalanceException("Insufficient Balance! Available balance: " + balance);
        }
        balance -= amount;
        recordTransactionUser();
        System.out.println("Withdrawn: " + amount);
    }

    double getBalance() {
        return balance;
    }

    void showBalance() {
        System.out.println("Current Balance: " + balance);
    }

    static int getTransactionUsersCount() {
        return transactionUsersCount;
    }

    static void showUsers() {
        System.out.println("Total ATM Users who performed transactions: " + transactionUsersCount);
    }
}

public class Exp04_ATMSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account currentAccount = new Account(0);
        int choice = 0;

        while (choice != 6) {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Balance Inquiry");
            System.out.println("4. Show Transaction User Count");
            System.out.println("5. Switch to New User Account");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter deposit amount: ");
                        currentAccount.deposit(sc.nextDouble());
                        break;

                    case 2:
                        System.out.print("Enter withdrawal amount: ");
                        currentAccount.withdraw(sc.nextDouble());
                        break;

                    case 3:
                        currentAccount.showBalance();
                        break;

                    case 4:
                        Account.showUsers();
                        break;

                    case 5:
                        currentAccount = new Account(0);
                        System.out.println("Switched to a new ATM user session.");
                        break;

                    case 6:
                        System.out.println("Thank you for using the ATM!");
                        break;

                    default:
                        throw new IllegalArgumentException("Invalid choice! Please select 1 to 6.");
                }
            } catch (InsufficientBalanceException e) {
                System.out.println("Checked Exception: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Unchecked Exception: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Unchecked Exception: Enter a valid numeric value!");
                sc.nextLine();
            }
        }

        Account.showUsers();
        sc.close();
    }
}
