package learning.expenses;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class ExpenseTracker {
    private final List<Expense> expenses = new ArrayList<>();
    private int nextId = 1;

    public Expense add(String description, Category category, BigDecimal amount, LocalDate date) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description is required.");
        }
        if (category == null || date == null) {
            throw new IllegalArgumentException("Category and date are required.");
        }
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
        BigDecimal exact;
        try {
            exact = amount.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Use at most two decimal places.");
        }
        Expense expense = new Expense(nextId++, description.strip(), category, exact, date);
        expenses.add(expense);
        return expense;
    }

    public List<Expense> list() {
        // Return an immutable snapshot; callers cannot modify our list.
        return List.copyOf(expenses);
    }

    public boolean remove(int id) {
        for (int i = 0; i < expenses.size(); i++) {
            if (expenses.get(i).id() == id) {
                expenses.remove(i);
                return true;
            }
        }
        return false;
    }

    public BigDecimal total() {
        BigDecimal result = BigDecimal.ZERO.setScale(2);
        for (Expense expense : expenses) {
            result = result.add(expense.amount());
        }
        return result;
    }

    public BigDecimal totalByCategory(Category category) {
        if (category == null) throw new IllegalArgumentException("Category is required.");
        BigDecimal result = BigDecimal.ZERO.setScale(2);
        for (Expense expense : expenses) {
            if (expense.category() == category) result = result.add(expense.amount());
        }
        return result;
    }
}
