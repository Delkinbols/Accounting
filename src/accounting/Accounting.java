import java.util.ArrayList;
import java.util.Scanner;

/**
 * Simple Accounting CLI Program
 * Simulates: Journalizing, Posting to Ledger, and Income Statement
 * Uses basic Java (ArrayList and classes only)
 */

class Transaction {
    String date;
    String accountTitle;
    double debit;
    double credit;

    public Transaction(String date, String accountTitle, double debit, double credit) {
        this.date = date;
        this.accountTitle = accountTitle;
        this.debit = debit;
        this.credit = credit;
    }
}

class LedgerAccount {
    String accountTitle;
    double totalDebit;
    double totalCredit;

    public LedgerAccount(String accountTitle) {
        this.accountTitle = accountTitle;
        this.totalDebit = 0;
        this.totalCredit = 0;
    }

    public void post(double debit, double credit) {
        this.totalDebit += debit;
        this.totalCredit += credit;
    }

    public double getBalance() {
        return totalDebit - totalCredit;
    }
}

public class Accounting {

    static ArrayList<Transaction> journal = new ArrayList<>();
    static ArrayList<LedgerAccount> ledger = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n====== SIMPLE ACCOUNTING SYSTEM ======");
            System.out.println("1. Journalize Transactions");
            System.out.println("2. View Journal Entries");
            System.out.println("3. Post to Ledger");
            System.out.println("4. View Ledger Accounts");
            System.out.println("5. Prepare Income Statement");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> journalize();
                case 2 -> viewJournal();
                case 3 -> postToLedger();
                case 4 -> viewLedger();
                case 5 -> prepareIncomeStatement();
                case 0 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }

    // Step 1: Journalizing — Input Transactions
    public static void journalize() {
        System.out.println("\n--- JOURNALIZING ---");
        System.out.print("Enter number of transactions: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nTransaction " + (i + 1));
            System.out.print("Date (YYYY-MM-DD): ");
            String date = sc.nextLine();
            System.out.print("Account Title: ");
            String account = sc.nextLine();
            System.out.print("Debit Amount: ");
            double debit = sc.nextDouble();
            System.out.print("Credit Amount: ");
            double credit = sc.nextDouble();
            sc.nextLine();

            journal.add(new Transaction(date, account, debit, credit));
        }

        System.out.println("\nTransactions successfully recorded!");
    }

    // Step 2: Display Journal
    public static void viewJournal() {
        System.out.println("\n--- JOURNAL ENTRIES ---");
        if (journal.isEmpty()) {
            System.out.println("No journal entries found.");
            return;
        }
        System.out.printf("%-12s %-20s %-10s %-10s%n", "Date", "Account Title", "Debit", "Credit");
        for (Transaction t : journal) {
            System.out.printf("%-12s %-20s %-10.2f %-10.2f%n", t.date, t.accountTitle, t.debit, t.credit);
        }
    }

    // Step 3: Posting to Ledger
    public static void postToLedger() {
        System.out.println("\n--- POSTING TO LEDGER ---");
        ledger.clear(); // reset ledger before posting

        for (Transaction t : journal) {
            LedgerAccount account = findLedgerAccount(t.accountTitle);
            if (account == null) {
                account = new LedgerAccount(t.accountTitle);
                ledger.add(account);
            }
            account.post(t.debit, t.credit);
        }

        System.out.println("Transactions successfully posted to ledger!");
    }

    // Find existing ledger account by title
    private static LedgerAccount findLedgerAccount(String title) {
        for (LedgerAccount acc : ledger) {
            if (acc.accountTitle.equalsIgnoreCase(title)) {
                return acc;
            }
        }
        return null;
    }

    // Step 4: Display Ledger
    public static void viewLedger() {
        System.out.println("\n--- LEDGER ACCOUNTS ---");
        if (ledger.isEmpty()) {
            System.out.println("Ledger is empty. Please post journal entries first.");
            return;
        }

        System.out.printf("%-20s %-10s %-10s %-10s%n", "Account Title", "Debit", "Credit", "Balance");
        for (LedgerAccount acc : ledger) {
            System.out.printf("%-20s %-10.2f %-10.2f %-10.2f%n",
                    acc.accountTitle, acc.totalDebit, acc.totalCredit, acc.getBalance());
        }
    }

    // Step 5: Prepare Income Statement
    public static void prepareIncomeStatement() {
        System.out.println("\n--- INCOME STATEMENT ---");
        if (ledger.isEmpty()) {
            System.out.println("No ledger data available. Please post journal entries first.");
            return;
        }

        double totalRevenue = 0, totalExpense = 0;

        for (LedgerAccount acc : ledger) {
            String name = acc.accountTitle.toLowerCase();
            if (name.contains("revenue") || name.contains("income") || name.contains("sales")) {
                totalRevenue += acc.getBalance();
            } else if (name.contains("expense") || name.contains("cost")) {
                totalExpense += acc.getBalance();
            }
        }

        double netIncome = totalRevenue - totalExpense;

        System.out.printf("Total Revenue: %.2f%n", totalRevenue);
        System.out.printf("Total Expenses: %.2f%n", totalExpense);
        System.out.printf("Net Income: %.2f%n", netIncome);
    }
}
