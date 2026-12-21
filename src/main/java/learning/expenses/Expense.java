package learning.expenses;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Immutable data carrier. The tracker validates values before creating entries. */
public record Expense(int id, String description, Category category,
                      BigDecimal amount, LocalDate date) {}
