import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class ExpenseTracker {
    private final List<Expense> expenses = new ArrayList<>();
    private final String filePath;

    public ExpenseTracker(String filePath) {
        this.filePath = filePath;
        loadFromFile();
    }

    public void addExpense(String category, double amount, LocalDate date, String description) {
        expenses.add(new Expense(category, amount, date, description));
        saveToFile();
    }

    public List<Expense> getAllExpenses() {
        return Collections.unmodifiableList(expenses);
    }

    public double getTotalSpending() {
        return expenses.stream().mapToDouble(Expense::getAmount).sum();
    }

    public Map<String, Double> getSpendingByCategory() {
        Map<String, Double> totals = new TreeMap<>();
        for (Expense e : expenses) {
            totals.merge(e.getCategory(), e.getAmount(), Double::sum);
        }
        return totals;
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Expense e : expenses) {
                writer.write(e.toCsv());
                writer.newLine();
            }
        } catch (IOException ex) {
            System.out.println("Warning: could not save expenses — " + ex.getMessage());
        }
    }

    private void loadFromFile() {
        File file = new File(filePath);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    expenses.add(Expense.fromCsv(line));
                }
            }
        } catch (IOException ex) {
            System.out.println("Warning: could not load expenses — " + ex.getMessage());
        }
    }
}
