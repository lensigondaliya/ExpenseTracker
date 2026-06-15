import java.time.LocalDate;

public class Expense {
    private String category;
    private double amount;
    private LocalDate date;
    private String description;

    public Expense(String category, double amount, LocalDate date, String description) {
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.description = description;
    }

    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public LocalDate getDate() { return date; }
    public String getDescription() { return description; }

    // CSV format: category,amount,date,description
    public String toCsv() {
        return String.join(",", category, String.valueOf(amount), date.toString(), description);
    }

    public static Expense fromCsv(String line) {
        String[] parts = line.split(",", 4);
        return new Expense(
            parts[0],
            Double.parseDouble(parts[1]),
            LocalDate.parse(parts[2]),
            parts[3]
        );
    }

    @Override
    public String toString() {
        return String.format("%-15s $%8.2f  %s  %s", category, amount, date, description);
    }
}
