package learning.expenses;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public final class App {
    public static void main(String[] args) {
        ExpenseTracker tracker = new ExpenseTracker();
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Expense Tracker");
            while (true) {
                System.out.println("\n1 Add  2 List  3 Remove  4 Category total  5 Total  0 Exit");
                if (!input.hasNextLine()) return;
                String choice = input.nextLine().strip();
                if (choice.equals("0")) return;
                try {
                    switch (choice) {
                        case "1" -> {
                            String description = ask(input, "Description");
                            Category category = category(input);
                            BigDecimal amount = new BigDecimal(ask(input, "Amount"));
                            LocalDate date = LocalDate.parse(ask(input, "Date (YYYY-MM-DD)"));
                            System.out.println("Added #" + tracker.add(description, category, amount, date).id());
                        }
                        case "2" -> {
                            if (tracker.list().isEmpty()) System.out.println("No expenses.");
                            for (Expense e : tracker.list()) {
                                System.out.printf("#%d | %s | %s | %s | %s%n",
                                        e.id(), e.date(), e.category(), e.description(), e.amount().toPlainString());
                            }
                        }
                        case "3" -> System.out.println(tracker.remove(Integer.parseInt(ask(input, "ID")))
                                ? "Removed." : "Not found.");
                        case "4" -> System.out.println("Category total: " + tracker.totalByCategory(category(input)));
                        case "5" -> System.out.println("Total: " + tracker.total());
                        default -> System.out.println("Choose a menu option.");
                    }
                } catch (DateTimeParseException e) {
                    System.out.println("Enter a valid date in YYYY-MM-DD format.");
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Error: " + e.getMessage());
                } catch (java.util.NoSuchElementException e) {
                    return;
                }
            }
        }
    }

    private static String ask(Scanner input, String label) {
        System.out.print(label + ": ");
        return input.nextLine().strip();
    }

    private static Category category(Scanner input) {
        return Category.valueOf(ask(input, "Category " + Arrays.toString(Category.values()))
                .toUpperCase(Locale.ROOT));
    }
}
