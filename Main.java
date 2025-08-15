import java.io.*;
import java.util.*;

class Account implements Serializable {
    private String accountNumber;
    private String holderName;
    private double balance;

    public Account(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public String getAccountNumber() {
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
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println("Invalid amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    @Override
    public String toString() {
        return "Account No: " + accountNumber + " | Holder: " + holderName + " | Balance: ₹" + balance;
    }
}

public class Main {
    private static final String FILE_NAME = "accounts.dat";
    private static HashMap<String, Account> accounts = new HashMap<>();

    @SuppressWarnings("unchecked")
    private static void loadAccounts() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            accounts = (HashMap<String, Account>) ois.readObject();
        } catch (FileNotFoundException e) {
            // First run, file not found — ignore
        } catch (Exception e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }
    }

    private static void saveAccounts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    private static void createAccount(Scanner sc) {
        System.out.print("Enter Account Number: ");
        String accNo = sc.next();
        if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists!");
            return;
        }
        System.out.print("Enter Holder Name: ");
        sc.nextLine(); // consume newline
        String name = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();
        accounts.put(accNo, new Account(accNo, name, balance));
        saveAccounts();
        System.out.println("Account created successfully!");
    }

    private static void deposit(Scanner sc) {
        System.out.print("Enter Account Number: ");
        String accNo = sc.next();
        Account acc = accounts.get(accNo);
        if (acc != null) {
            System.out.print("Enter Amount to Deposit: ");
            double amount = sc.nextDouble();
            acc.deposit(amount);
            saveAccounts();
        } else {
            System.out.println("Account not found!");
        }
    }

    private static void withdraw(Scanner sc) {
        System.out.print("Enter Account Number: ");
        String accNo = sc.next();
        Account acc = accounts.get(accNo);
        if (acc != null) {
            System.out.print("Enter Amount to Withdraw: ");
            double amount = sc.nextDouble();
            acc.withdraw(amount);
            saveAccounts();
        } else {
            System.out.println("Account not found!");
        }
    }

    private static void checkBalance(Scanner sc) {
        System.out.print("Enter Account Number: ");
        String accNo = sc.next();
        Account acc = accounts.get(accNo);
        if (acc != null) {
            System.out.println("Balance: ₹" + acc.getBalance());
        } else {
            System.out.println("Account not found!");
        }
    }

    private static void viewAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found!");
        } else {
            for (Account acc : accounts.values()) {
                System.out.println(acc);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        loadAccounts();

        while (true) {
            System.out.println("\n=== Bank Management System ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. View All Accounts");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> createAccount(sc);
                case 2 -> deposit(sc);
                case 3 -> withdraw(sc);
                case 4 -> checkBalance(sc);
                case 5 -> viewAllAccounts();
                case 6 -> {
                    System.out.println("Thank you for using the system!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
