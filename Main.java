import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

enum Type {
    INCOME, EXPENSE
}

class Transaction {
    private int id;
    private String title;
    private String category;
    private double amount;
    private Type type;

    public Transaction(int id, String title, String category,
                       double amount, Type type) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public Type getType() {
        return type;
    }

    public void display() {
        System.out.printf("%-5d %-15s %-15s %-10.2f %-10s%n",
                id, title, category, amount, type);
    }
}

public class Main {
    private static final ArrayList<Transaction> transactions =
            new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    private static int nextId = 1;
    private static double monthlyBudget = 0;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\\n===== SMART EXPENSE TRACKER =====");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transactions");
            System.out.println("4. View Financial Summary");
            System.out.println("5. Search by Category");
            System.out.println("6. Sort by Amount");
            System.out.println("7. Category-wise Report");
            System.out.println("8. Set Budget");
            System.out.println("9. Exit");

            choice = readInt("Enter choice: ");

            switch (choice) {
                case 1:
                    addTransaction(Type.INCOME);
                    break;
                case 2:
                    addTransaction(Type.EXPENSE);
                    break;
                case 3:
                    viewTransactions();
                    break;
                case 4:
                    showSummary();
                    break;
                case 5:
                    searchCategory();
                    break;
                case 6:
                    sortTransactions();
                    break;
                case 7:
                    categoryReport();
                    break;
                case 8:
                    setBudget();
                    break;
                case 9:
                    System.out.println("Thank you for using Smart Expense Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 9);

        sc.close();
    }

    private static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readAmount(String message) {
        while (true) {
            try {
                System.out.print(message);
                double amount = Double.parseDouble(sc.nextLine().trim());

                if (Double.isFinite(amount) && amount > 0) {
                    return amount;
                }

                System.out.println("Amount must be a positive number.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    private static void addTransaction(Type type) {
        System.out.print("Enter title: ");
        String title = sc.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }

        System.out.print("Enter category: ");
        String category = sc.nextLine().trim();

        if (category.isEmpty()) {
            System.out.println("Category cannot be empty.");
            return;
        }

        double amount = readAmount("Enter amount: ");

        Transaction transaction = new Transaction(
                nextId++, title, category, amount, type);
        transactions.add(transaction);

        System.out.println("Transaction added successfully!");
        checkBudget();
    }

    private static void viewTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.printf("%-5s %-15s %-15s %-10s %-10s%n",
                "ID", "Title", "Category", "Amount", "Type");

        for (Transaction transaction : transactions) {
            transaction.display();
        }
    }

    private static double calculateTotal(Type type) {
        double total = 0;

        for (Transaction transaction : transactions) {
            if (transaction.getType() == type) {
                total += transaction.getAmount();
            }
        }

        return total;
    }

    private static void showSummary() {
        double income = calculateTotal(Type.INCOME);
        double expenses = calculateTotal(Type.EXPENSE);
        double balance = income - expenses;

        System.out.println("\\n===== FINANCIAL SUMMARY =====");
        System.out.printf("Total Income: %.2f%n", income);
        System.out.printf("Total Expenses: %.2f%n", expenses);
        System.out.printf("Current Balance: %.2f%n", balance);

        if (balance < 0) {
            System.out.println("Warning: Expenses exceed income!");
        }
    }

    private static void searchCategory() {
        System.out.print("Enter category to search: ");
        String category = sc.nextLine().trim();
        boolean found = false;

        for (Transaction transaction : transactions) {
            if (transaction.getCategory().equalsIgnoreCase(category)) {
                transaction.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching transactions found.");
        }
    }

    private static void sortTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions to sort.");
            return;
        }

        Collections.sort(
                transactions,
                Comparator.comparingDouble(Transaction::getAmount)
        );

        System.out.println("Transactions sorted by amount (lowest first):");
        viewTransactions();
    }

    private static void categoryReport() {
        HashMap<String, Double> report = new HashMap<>();

        for (Transaction transaction : transactions) {
            if (transaction.getType() == Type.EXPENSE) {
                String category = transaction.getCategory();
                report.put(
                        category,
                        report.getOrDefault(category, 0.0)
                                + transaction.getAmount()
                );
            }
        }

        if (report.isEmpty()) {
            System.out.println("No expense records found.");
            return;
        }

        System.out.println("\\n===== CATEGORY-WISE EXPENSE REPORT =====");
        for (String category : report.keySet()) {
            System.out.printf("%s: %.2f%n",
                    category, report.get(category));
        }
    }

    private static void setBudget() {
        monthlyBudget = readAmount("Enter monthly budget: ");
        System.out.println("Monthly budget set successfully!");
        checkBudget();
    }

    private static void checkBudget() {
        if (monthlyBudget <= 0) {
            return;
        }

        double expenses = calculateTotal(Type.EXPENSE);

        if (expenses > monthlyBudget) {
            System.out.println("ALERT: Monthly budget exceeded!");
        } else if (expenses >= monthlyBudget * 0.8) {
            System.out.println("WARNING: You have used at least 80% of your budget!");
        }
    }
}
