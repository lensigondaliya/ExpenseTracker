# Expense Tracker

A command-line expense tracking application built in Java. Log expenses with categories, amounts, dates, and descriptions. Data persists between sessions via a local CSV file.

## Features

- Add expenses with category, amount, date, and description
- View all expenses in a formatted table
- View total spending across all entries
- View spending broken down by category with percentage share
- Automatic persistence — data saves on every change and reloads on startup

## Project Structure

```
ExpenseTracker/
├── src/
│   ├── Main.java            # CLI menu and user input handling
│   ├── ExpenseTracker.java  # Core logic, file I/O
│   └── Expense.java         # Expense model and CSV serialization
├── expenses.csv             # Auto-generated data file (created on first run)
└── README.md
```

## Requirements

- Java 11 or higher

## Getting Started

### Compile

```bash
javac src/*.java -d out
```

### Run

```bash
java -cp out Main
```

The `expenses.csv` data file is created automatically in the directory where you run the program.

### Run in IntelliJ IDEA

Open the project, set `src/` as the sources root, and run `Main.java` directly.

## Usage

```
=== Expense Tracker ===

1. Add expense
2. View all expenses
3. View total spending
4. View spending by category
5. Exit
Choose an option:
```

### Adding an Expense

```
Category (e.g. Food, Transport, Entertainment): Food
Amount: $24.99
Date (YYYY-MM-DD, or press Enter for today): 
Description: Grocery run
Expense added: $24.99 for Food on 2026-06-15
```

Pressing Enter on the date field defaults to today's date.

### Viewing All Expenses

```
--- All Expenses ---
Category            Amount  Date          Description
-----------------------------------------------------------------
Food            $   24.99  2026-06-15  Grocery run
Transport       $    3.75  2026-06-14  Bus fare
Entertainment   $   15.00  2026-06-13  Movie ticket
-----------------------------------------------------------------
Total: $43.74 across 3 expense(s)
```

### Viewing Spending by Category

```
--- Spending by Category ---
Entertainment        $   15.00  (34.3%)
Food                 $   24.99  (57.1%)
Transport            $    3.75  (8.6%)
TOTAL                $   43.74
```

## Data Storage

Expenses are stored in `expenses.csv` using a simple comma-separated format:

```
category,amount,date,description
Food,24.99,2026-06-15,Grocery run
Transport,3.75,2026-06-14,Bus fare
```

The file is updated automatically after every new expense. You can back it up, move it, or open it in any spreadsheet application.

## Tech Stack

- **Language:** Java 11+
- **I/O:** `java.io` (BufferedReader / BufferedWriter)
- **Date handling:** `java.time.LocalDate`
- **No external dependencies**
