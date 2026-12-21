package learning.expenses;

import java.math.BigDecimal;
import java.time.LocalDate;

public final class ProjectTests {
    private static int checks;
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
        checks++;
    }
    private static void rejects(Runnable action, String message) {
        try { action.run(); }
        catch (IllegalArgumentException | IllegalStateException expected) { checks++; return; }
        throw new AssertionError(message);
    }

    public static void main(String[] args) {
        ExpenseTracker tracker = new ExpenseTracker();
        LocalDate day = LocalDate.of(2026, 1, 1);
        check(tracker.total().equals(new BigDecimal("0.00")), "Empty total");
        Expense lunch = tracker.add(" Lunch ", Category.FOOD, new BigDecimal("125.50"), day);
        Expense fare = tracker.add("Bus", Category.TRANSPORT, new BigDecimal("60"), day);
        tracker.add("Snack", Category.FOOD, new BigDecimal("24.50"), day);
        check(lunch.id() == 1 && fare.id() == 2, "Unique sequential IDs");
        check(lunch.description().equals("Lunch"), "Trimmed description");
        check(tracker.list().size() == 3, "List size");
        check(tracker.total().equals(new BigDecimal("210.00")), "Total");
        check(tracker.totalByCategory(Category.FOOD).equals(new BigDecimal("150.00")), "Category total");
        check(tracker.totalByCategory(Category.OTHER).equals(new BigDecimal("0.00")), "Empty category");
        rejects(() -> tracker.add(" ", Category.FOOD, BigDecimal.ONE, day), "Reject blank");
        rejects(() -> tracker.add("Invalid", Category.FOOD, BigDecimal.ZERO, day), "Reject zero");
        rejects(() -> tracker.add("Invalid", Category.FOOD, new BigDecimal("-2"), day), "Reject negative");
        rejects(() -> tracker.add("Invalid", Category.FOOD, new BigDecimal("1.001"), day), "Reject precision");
        rejects(() -> tracker.add("Invalid", null, BigDecimal.ONE, day), "Reject null category");
        check(tracker.list().size() == 3, "Invalid entries do not mutate the tracker");
        check(tracker.remove(fare.id()), "Remove existing");
        check(!tracker.remove(fare.id()), "Remove missing");
        check(tracker.total().equals(new BigDecimal("150.00")), "Total after remove");
        check(tracker.add("Coffee", Category.FOOD, BigDecimal.ONE, day).id() == 4, "IDs not recycled");
        var snapshot = tracker.list();
        try { snapshot.clear(); throw new AssertionError("Snapshot must be immutable"); }
        catch (UnsupportedOperationException expected) { checks++; }
        System.out.println("PASS: " + checks + " expense checks");
    }
}
