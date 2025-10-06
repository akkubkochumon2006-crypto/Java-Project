import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    // Account class to hold user details and perform operations
    static class Account {
        private String accountHolderName;
        private String email;
        private String phone;
        private String bankName;
        private String accountNumber;
        private String accountId;
        private double balance;

        // Constructor
        public Account(String accountHolderName, String email, String phone, String bankName) {
            this.accountHolderName = accountHolderName;
            this.email = email;
            this.phone = phone;
            this.bankName = bankName;
            this.accountNumber = generateAccountNumber();
            this.accountId = generateAccountId();
            this.balance = 0.0;
        }

        private String generateAccountNumber() {
            return "ACC" + (int) (Math.random() * 1000000);
        }

        private String generateAccountId() {
            return "ID" + (int) (Math.random() * 100000);
        }

        public void creditAmount(double amount) {
            balance += amount;
            System.out.println("₹" + amount + " credited. New balance: ₹" + balance);
        }

        public void debitAmount(double amount) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("₹" + amount + " debited. New balance: ₹" + balance);
            } else {
                System.out.println("Insufficient balance to debit ₹" + amount);
            }
        }

        public double viewBalance() {
            return balance;
        }

        public void displayDetails() {
            System.out.println("Account Holder: " + accountHolderName);
            System.out.println("Email: " + email);
            System.out.println("Phone: " + phone);
            System.out.println("Bank: " + bankName);
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Account ID: " + accountId);
            System.out.println("Balance: ₹" + balance);
        }

        public String getAccountId() {
            return accountId;
        }

        public String getAccountNumber() {
            return accountNumber;
        }
    }

    // AccountManager class
    static class AccountManager {
        private List<Account> accounts;

        public AccountManager() {
            accounts = new ArrayList<>();
        }

        public Account createAccount(String accountHolderName, String email, String phone, String bankName) {
            Account newAccount = new Account(accountHolderName, email, phone, bankName);
            accounts.add(newAccount);
            System.out.println("✅ Account created successfully!");
            System.out.println("🔐 Your account number is: " + newAccount.getAccountNumber());
            System.out.println("🆔 Your account ID is: " + newAccount.getAccountId());
            return newAccount;
        }

        public Account searchAccount(String accountId) {
            for (Account account : accounts) {
                if (account.getAccountId().equalsIgnoreCase(accountId)) {
                    return account;
                }
            }
            System.out.println("❌ No account found with ID: " + accountId);
            return null;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AccountManager accountManager = new AccountManager();

        while (true) {
            System.out.println("\n======= Bank Account System =======");
            System.out.println("1. Create New Account");
            System.out.println("2. Credit Amount");
            System.out.println("3. Debit Amount");
            System.out.println("4. View Balance");
            System.out.println("5. View Account Details");
            System.out.println("6. Exit");
            System.out.print("Choose an option (1-6): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline after int input

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Holder Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = scanner.nextLine();

                    System.out.print("Enter Bank Name: ");
                    String bankName = scanner.nextLine();

                    accountManager.createAccount(name, email, phone, bankName);
                    break;

                case 2:
                    System.out.print("Enter Account ID to Credit: ");
                    String creditId = scanner.nextLine();
                    Account creditAcc = accountManager.searchAccount(creditId);
                    if (creditAcc != null) {
                        System.out.print("Enter Amount to Credit: ₹");
                        double amount = scanner.nextDouble();
                        scanner.nextLine(); // Fix to avoid input skip
                        creditAcc.creditAmount(amount);
                    }
                    break;

                case 3:
                    System.out.print("Enter Account ID to Debit: ");
                    String debitId = scanner.nextLine();
                    Account debitAcc = accountManager.searchAccount(debitId);
                    if (debitAcc != null) {
                        System.out.print("Enter Amount to Debit: ₹");
                        double amount = scanner.nextDouble();
                        scanner.nextLine(); // Fix to avoid input skip
                        debitAcc.debitAmount(amount);
                    }
                    break;

                case 4:
                    System.out.print("Enter Account ID to View Balance: ");
                    String balanceId = scanner.nextLine();
                    Account balanceAcc = accountManager.searchAccount(balanceId);
                    if (balanceAcc != null) {
                        System.out.println("💰 Current Balance: ₹" + balanceAcc.viewBalance());
                    }
                    break;

                case 5:
                    System.out.print("Enter Account ID to View Details: ");
                    String detailId = scanner.nextLine();
                    Account detailAcc = accountManager.searchAccount(detailId);
                    if (detailAcc != null) {
                        detailAcc.displayDetails();
                    }
                    break;

                case 6:
                    System.out.println("👋 Thank you for using the Bank Account System!");
                    scanner.close();
                    return;

                default:
                    System.out.println("❗ Invalid choice. Please choose between 1-6.");
            }
        }
    }
}
