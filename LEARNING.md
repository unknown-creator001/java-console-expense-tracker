# Project 1 — Console Expense Tracker

## Goal

Learn how input becomes validated data, how a program stores objects, and how loops and methods implement business rules. Start with an empty tracker; add these sample expenses: FOOD 125.50, TRANSPORT 60.00, FOOD 24.50. The total should be 210.00 and FOOD should be 150.00.

Study each milestone briefly, then implement it on your own branch. Do not copy main before trying. Use the CLI to verify each milestone as you complete it, then commit your work. The combined test suite checks all milestones once implemented.

## Quick Java concepts before coding

Try these small examples in JShell (run jshell in a terminal), or in a temporary main method.

    int count = 0;
    count = count + 1;
    System.out.println(count);  // 1

    int score = 5;
    if (score > 0) System.out.println("positive");

    for (int i = 0; i < 3; i++) {
        System.out.println(i);  // 0, 1, 2
    }

A variable has a declared type and holds a value. An if statement selects a path; a loop repeats a block. A method accepts arguments and returns a result. In a class, a field belongs to the object and persists between method calls; a local variable exists while its method executes.

    import java.math.BigDecimal;
    import java.util.ArrayList;
    var amounts = new ArrayList<BigDecimal>();
    amounts.add(new BigDecimal("1.20"));
    BigDecimal sum = BigDecimal.ZERO;
    for (BigDecimal value : amounts) sum = sum.add(value);
    System.out.println(sum);  // 1.20

An ArrayList stores elements in insertion order. A record models a fixed collection of values; new Expense(...) creates an instance and expense.description() reads a field. An enum restricts values to a declared set. Use exceptions to signal input or business-rule failures instead of storing invalid data.

## 1. Trace a Java program (30–45 min)

Read App.main. The scanner reads characters as strings, the while loop repeats the menu, and switch selects an operation. Trace input 5 then 0. Identify the variable holding the tracker and explain why it is created outside the loop.

Exercise: print a welcome message and add a new menu option that prints today's date. Run the app twice.

## 2. Model one expense (45–60 min)

Read Category and Expense. An enum limits a variable to named choices. A record creates a fixed data carrier with accessors such as amount(). LocalDate is for dates; BigDecimal represents exact decimal amounts. Do not use double for currency.

Implement add in ExpenseTracker. Validate description (not blank), category/date (not null), and positive amount with no nonzero digits beyond two decimal places. Strip outer spaces. Generate a positive unique integer ID, then add to the ArrayList. Do not increment the ID before validation succeeds.

Example: add("Lunch", FOOD, 125.50, 2026-01-01) returns an expense whose id is 1.
Try amount 0, -1, and 1.001.

## 3. Collections and iteration (45–60 min)

Implement list and remove. List.copyOf returns a snapshot that callers cannot mutate. A remove operation finds an ID; return true for a removed entry and false for unknown IDs. Do not recycle IDs.

Implement total and totalByCategory by starting with BigDecimal.ZERO.setScale(2) and looping through expenses. Assign the result of add: BigDecimal is immutable. Compare category enum values with ==.

## 4. Validation and error handling (30–45 min)

Run ProjectTests. Review App's catch block: invalid input should display an error, not terminate the menu. Try a nonnumeric menu choice, an invalid amount and date, and an unrecognized category. Make the error messages actionable. Add tests for blank description, negative amount and removing an unknown ID.

## 5. Independent challenges (60–90 min)

- Add a date-range filter (inclusive, reject reversed ranges).
- Add an edit feature while preserving ID.
- Save/load entries from a text file with a documented format and handle missing or corrupted files.
- Write a new test before each change; run tests again after implementation.

These are extensions and not part of the reference solution.

## Checkpoint: done when

- [ ] Add three sample expenses and see the expected totals.
- [ ] Explain String versus enum, LocalDate, BigDecimal, ArrayList and immutable snapshots.
- [ ] Predict the output of removing ID 2 and recalculating the totals.
- [ ] All supplied tests pass on your learning branch.
- [ ] Implement at least one extension without copying the reference.

Limitations: this is not a real budgeting tool; there is no persistence, currency conversion, authentication, or concurrent access. Amounts are generic units to practice exact decimal arithmetic.
