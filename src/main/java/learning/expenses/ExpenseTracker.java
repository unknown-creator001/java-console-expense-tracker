package learning.expenses;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class ExpenseTracker {
    private final List<Expense> expenses = new ArrayList<>();
    private int nextId = 1;

    public Expense add(String description, Category category, BigDecimal amount, LocalDate date) {
        // TODO milestone 2: validate, normalize, assign ID, store and return.
        throw new IllegalStateException("TODO: add expense");
    }

    public List<Expense> list() {
        // TODO milestone 3: return an immutable snapshot.
        throw new IllegalStateException("TODO: list expenses");
    }

    public boolean remove(int id) {
        // TODO milestone 3: search by ID and remove exactly one entry.
        throw new IllegalStateException("TODO: remove expense");
    }

    public BigDecimal total() {
        // TODO milestone 3: start with a two-decimal zero and add amounts.
        throw new IllegalStateException("TODO: total");
    }

    public BigDecimal totalByCategory(Category category) {
        // TODO milestone 3: sum just the matching category.
        throw new IllegalStateException("TODO: category total");
    }
}
