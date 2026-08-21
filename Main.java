import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {

    String name;
    int accountNumber;
    double balance;

    ArrayList<String> transactions = new ArrayList<>();

    BankAccount(String name, int accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;

        transactions.add("Account created with balance: ₹" + balance);
    }

    void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;

            transactions.add("Deposited: ₹" + amount);

            System.out.println("Amount deposited successfully.");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    void withdraw(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid amount.");

        } else if (amount <= balance) {

            balance = balance - amount;

            transactions.add("Withdrawn: ₹" + amount);

            System.out.println("Amount withdrawn successfully.");

        } else {

            System.out.println("Insufficient balance.");
        }
    }

    void displayAccount() {

        System.out.println("\n--- Account Details ---");
        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: ₹" + balance);
    }

    void showTransactions() {

        System.out.println("\n--- Transaction History ---");

        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter account number: ");
        int accountNumber = sc.nextInt();

        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();

        BankAccount account =
                new BankAccount(name, accountNumber, balance);

        int choice;

        do {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Account Details");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter deposit amount: ");
                    double depositAmount = sc.nextDouble();

                    account.deposit(depositAmount);

                    break;

                case 2:

                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();

                    account.withdraw(withdrawAmount);

                    break;

                case 3:

                    System.out.println(
                            "Current Balance: ₹" + account.balance
                    );

                    break;

                case 4:

                    account.displayAccount();

                    break;

                case 5:

                    account.showTransactions();

                    break;

                case 6:

                    System.out.println(
                            "Thank you for using the Bank Management System."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice. Please try again."
                    );
            }

        } while (choice != 6);

        sc.close();
    }
}