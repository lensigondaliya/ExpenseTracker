import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final String DATA_FILE = "expenses.csv";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ExpenseTracker tracker = new ExpenseTracker(DATA_FILE);
        System.out.println("=== Expense Tracker ===");

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addExpense(tracker);
                case "2" -> viewAllExpenses(tracker);
                case "3" -> viewTotalSpending(tracker);
                case "4" -> viewByCategory(tracker);
                case "5" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option. Please enter 1-5.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1. Add expense");
        System.out.println("2. View all expenses");
        System.out.println("3. View total spending");
        System.out.println("4. View spending by category");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addExpense(ExpenseTracker tracker) {
        System.out.print("Category (e.g. Food, Transport, Entertainment): ");
        String category = scanner.nextLine().trim();
        if (category.isEmpty()) { System.out.println("Category cannot be empty."); return; }

        System.out.print("Amount: $");
        double amount;
        try {
            amount = Double.parseDouble(scanner.nextLine().trim());
            if (amount <= 0) { System.out.println("Amount must be positive."); return; }
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
            return;
        }

        System.out.print("Date (YYYY-MM-DD, or press Enter for today): ");
        String dateInput = scanner.nextLine().trim();
        LocalDate date;
        if (dateInput.isEmpty()) {
            date = LocalDate.now();
        } else {
            try {
                date = LocalDate.parse(dateInput);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Use YYYY-MM-DD.");
                return;
            }
        }

        System.out.print("Description: ");
        String description = scanner.nextLine().trim();
        // Commas in description would break CSV — replace with semicolons
        description = description.replace(",", ";");

        tracker.addExpense(category, amount, date, description);
        System.out.printf("Expense added: $%.2f for %s on %s%n", amount, category, date);
    }

    private static void viewAllExpenses(ExpenseTracker tracker) {
        List<Expense> expenses = tracker.getAllExpenses();
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        System.out.println("\n--- All Expenses ---");
        System.out.printf("%-15s %10s  %-12s  %s%n", "Category", "Amount", "Date", "Description");
        System.out.println("-".repeat(65));
        for (Expense e : expenses) {
            System.out.println(e);
        }
        System.out.println("-".repeat(65));
        System.out.printf("Total: $%.2f across %d expense(s)%n", tracker.getTotalSpending(), expenses.size());
    }

    private static void viewTotalSpending(ExpenseTracker tracker) {
        System.out.printf("%nTotal spending: $%.2f%n", tracker.getTotalSpending());
    }

    private static void viewByCategory(ExpenseTracker tracker) {
        Map<String, Double> byCategory = tracker.getSpendingByCategory();
        if (byCategory.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        System.out.println("\n--- Spending by Category ---");
        double total = tracker.getTotalSpending();
        for (Map.Entry<String, Double> entry : byCategory.entrySet()) {
            double pct = (entry.getValue() / total) * 100;
            System.out.printf("%-20s $%8.2f  (%.1f%%)%n", entry.getKey(), entry.getValue(), pct);
        }
        System.out.printf("%-20s $%8.2f%n", "TOTAL", total);
    }
}
