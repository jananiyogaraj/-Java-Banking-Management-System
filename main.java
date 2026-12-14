
import java.util.ArrayList;
import java.util.Scanner;

interface Transaction {
    void showTransactionHistory();
}

abstract class BankAccount implements Transaction {
    private int accountNumber;
    private String holderName;
    private double balance;

    protected ArrayList<String> history = new ArrayList<>();

    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        history.add("Account created with balance: " + balance);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            history.add("Deposited: " + amount);
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Enter a valid amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a valid amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            history.add("Withdrawn: " + amount);
            System.out.println("Withdrawal successful.");
        }
    }

    public abstract String getAccountType();

    public void displayAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + holderName);
        System.out.println("Account Type: " + getAccountType());
        System.out.println("Balance: " + balance);
    }

    @Override
    public void showTransactionHistory() {
        System.out.println("Transaction History:");
        for (String item : history) {
            System.out.println(item);
        }
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }
}

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<BankAccount> accounts = new ArrayList<>();

    static BankAccount findAccount(int number) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == number) {
                return account;
            }
        }
        return null;
    }

    static void createAccount() {
        try {
            System.out.print("Enter Account Number: ");
            int number = Integer.parseInt(sc.nextLine());

            if (findAccount(number) != null) {
                System.out.println("Account number already exists.");
                return;
            }

            System.out.print("Enter Account Holder Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Initial Balance: ");
            double balance = Double.parseDouble(sc.nextLine());

            if (balance < 0) {
                System.out.println("Balance cannot be negative.");
                return;
            }

            BankAccount account =
                new SavingsAccount(number, name, balance);

            accounts.add(account);
            System.out.println("Account created successfully.");

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers.");
        }
    }

    static void depositMoney() {
        try {
            System.out.print("Enter Account Number: ");
            int number = Integer.parseInt(sc.nextLine());

            BankAccount account = findAccount(number);

            if (account == null) {
                System.out.println("Account not found.");
                return;
            }

            System.out.print("Enter Deposit Amount: ");
            double amount = Double.parseDouble(sc.nextLine());
            account.deposit(amount);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    static void withdrawMoney() {
        try {
            System.out.print("Enter Account Number: ");
            int number = Integer.parseInt(sc.nextLine());

            BankAccount account = findAccount(number);

            if (account == null) {
                System.out.println("Account not found.");
                return;
            }

            System.out.print("Enter Withdrawal Amount: ");
            double amount = Double.parseDouble(sc.nextLine());
            account.withdraw(amount);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    static void checkBalance() {
        try {
            System.out.print("Enter Account Number: ");
            int number = Integer.parseInt(sc.nextLine());

            BankAccount account = findAccount(number);

            if (account == null) {
                System.out.println("Account not found.");
            } else {
                account.displayAccount();
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid account number.");
        }
    }

    static void showHistory() {
        try {
            System.out.print("Enter Account Number: ");
            int number = Integer.parseInt(sc.nextLine());

            BankAccount account = findAccount(number);

            if (account == null) {
                System.out.println("Account not found.");
            } else {
                account.showTransactionHistory();
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid account number.");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        createAccount();
                        break;
                    case 2:
                        depositMoney();
                        break;
                    case 3:
                        withdrawMoney();
                        break;
                    case 4:
                        checkBalance();
                        break;
                    case 5:
                        showHistory();
                        break;
                    case 6:
                        System.out.println("Thank you for using our system!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid menu choice.");
            }
        }
    }
}
