
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class ExpenseTracker {

    static class Expense {
        String category;
        String description;
        double amount;

        Expense(String category, String description, double amount) {
            this.category = category;
            this.description = description;
            this.amount = amount;
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            input.useLocale(Locale.US);

            while (true) {
                System.out.println("=====================================");
                System.out.println("   STUDENT ALLOWANCE & EXPENSE TRACKER");
                System.out.println("=====================================");

                String studentName = readNonEmptyText(input, "Enter Student Name: ");
                double allowance = readPositiveNumber(input, "Enter Allowance Amount: ₱");

                List<Expense> expenses = readExpenses(input);

                // NEW FEATURE 1: Edit Expense
                editExpenses(input, expenses);

                // NEW FEATURE 2: Savings Goal
                double savingsGoal = readPositiveNumber(input, "Enter Your Savings Goal: ₱");

                printSummary(studentName, allowance, expenses, savingsGoal);

                if (!readYesNo(input, "\nTrack Again? (yes/no): ")) {
                    System.out.println("Thank you for using the Expense Tracker!");
                    break;
                }
                System.out.println();
            }
        }
    }

    private static String readNonEmptyText(Scanner input, String prompt) {
        String value;

        while (true) {
            System.out.print(prompt);
            value = input.nextLine().trim();

            if (!value.isEmpty()) break;

            System.out.println("❌ Please enter a valid name — cannot be blank.");
        }

        return value;
    }

    private static double readPositiveNumber(Scanner input, String prompt) {
        double value;

        while (true) {
            try {
                System.out.print(prompt);
                value = Double.parseDouble(input.nextLine().trim());

                if (Double.isFinite(value) && value > 0) break;

                System.out.println("❌ Amount must be greater than 0.");

            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number.");
            }
        }

        return value;
    }

    private static int readPositiveInteger(Scanner input, String prompt, int max) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(input.nextLine().trim());

                if (value >= 1 && value <= max) {
                    return value;
                }

                System.out.println("❌ Please enter a valid number.");

            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number.");
            }
        }
    }

    private static boolean readYesNo(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = input.nextLine().trim().toLowerCase();

            if (answer.equals("yes") || answer.equals("y")) return true;
            if (answer.equals("no") || answer.equals("n")) return false;

            System.out.println("❌ Please answer 'yes' or 'no'.");
        }
    }

    private static String readCategory(Scanner input) {
        while (true) {
            System.out.println("\n📂 Choose a Category:");
            System.out.println("1 - 🍔 Food & Meals");
            System.out.println("2 - 🚌 Transportation");
            System.out.println("3 - 📚 School Supplies");
            System.out.println("4 - 🛍️ Personal Items");
            System.out.println("5 - 📝 Other");
            System.out.print("Enter choice (1-5): ");

            String choice = input.nextLine().trim();

            switch (choice) {
                case "1": return "🍔 Food & Meals";
                case "2": return "🚌 Transportation";
                case "3": return "📚 School Supplies";
                case "4": return "🛍️ Personal Items";
                case "5": return "📝 Other";
                default:
                    System.out.println("❌ Please enter a number from 1 to 5.");
            }
        }
    }

    private static List<Expense> readExpenses(Scanner input) {
        List<Expense> expenseList = new ArrayList<>();

        while (true) {
            if (!readYesNo(input, "\nAdd an Expense? (yes/no): ")) break;

            String category = readCategory(input);
            String desc = readNonEmptyText(input, "Enter Expense Description: ");
            double amount = readPositiveNumber(input, "Enter Expense Amount: ₱");

            expenseList.add(new Expense(category, desc, amount));

            System.out.printf("✅ Expense Saved: %s | %s - ₱%,.2f%n",
                    category, desc, amount);
        }

        return expenseList;
    }

    // NEW FEATURE 1: EDIT EXPENSE
    private static void editExpenses(Scanner input, List<Expense> expenses) {

        if (expenses.isEmpty()) {
            System.out.println("\nNo expenses available to edit.");
            return;
        }

        while (readYesNo(input, "\nWould you like to edit an expense? (yes/no): ")) {

            System.out.println("\n========== EDIT EXPENSE ==========");

            for (int i = 0; i < expenses.size(); i++) {
                Expense e = expenses.get(i);

                System.out.printf("%d. %s | %s - ₱%,.2f%n",
                        i + 1, e.category, e.description, e.amount);
            }

            System.out.println("0. Cancel Editing");

            int choice = readPositiveInteger(input,
                    "Choose expense number (1-" + expenses.size() + ") or enter 0 to cancel: ",
                    expenses.size());

            Expense selected = expenses.get(choice - 1);

            System.out.println("\nSelected Expense: " + selected.description);

            System.out.println("\nWhat would you like to edit?");
            System.out.println("1 - Edit Category");
            System.out.println("2 - Edit Description");
            System.out.println("3 - Edit Amount");
            System.out.println("4 - Cancel");

            int option;

            while (true) {
                try {
                    System.out.print("Enter choice (1-4): ");
                    option = Integer.parseInt(input.nextLine().trim());

                    if (option >= 1 && option <= 4) break;

                    System.out.println("❌ Please enter a number from 1 to 4.");

                } catch (NumberFormatException e) {
                    System.out.println("❌ Please enter a valid number.");
                }
            }

            switch (option) {
                case 1:
                    selected.category = readCategory(input);
                    System.out.println("✅ Expense category updated!");
                    break;

                case 2:
                    selected.description = readNonEmptyText(input,
                            "Enter New Description: ");
                    System.out.println("✅ Expense description updated!");
                    break;

                case 3:
                    selected.amount = readPositiveNumber(input,
                            "Enter New Expense Amount: ₱");
                    System.out.println("✅ Expense amount updated!");
                    break;

                case 4:
                    System.out.println("Editing cancelled.");
                    break;
            }
        }
    }

    // NEW FEATURE 2: SAVINGS GOAL
    private static void checkSavingsGoal(double balance, double savingsGoal) {

        System.out.println("\n========== SAVINGS GOAL ==========");
        System.out.printf("Your Savings Goal:    ₱%,.2f%n", savingsGoal);
        System.out.printf("Your Current Balance: ₱%,.2f%n", balance);

        if (balance >= savingsGoal) {
            System.out.println("🎉 Congratulations! You achieved your savings goal!");
            System.out.printf("Extra Savings:        ₱%,.2f%n",
                    balance - savingsGoal);

        } else {
            System.out.println("⚠️ Savings goal not yet achieved.");

            System.out.printf("Amount Needed:        ₱%,.2f%n",
                    savingsGoal - balance);
        }

        System.out.println("==================================");
    }

    private static void printSummary(String name, double allowance,
                                     List<Expense> expenses, double savingsGoal) {

        double totalExpenses = 0;

        for (Expense e : expenses) {
            totalExpenses += e.amount;
        }

        double balance = allowance - totalExpenses;

        String status;

        if (balance > 0) {
            status = "within budget ✅";
        } else if (balance == 0) {
            status = "exact budget ✅";
        } else {
            status = "over budget ⚠️";
        }

        System.out.println("\n========== SUMMARY: " + name.toUpperCase() + " ==========");

        System.out.printf("Total Allowance:   ₱%,.2f%n", allowance);

        if (!expenses.isEmpty()) {
            System.out.println("\n📋 EXPENSES:");

            for (Expense e : expenses) {
                System.out.printf("  %s | %s - ₱%,.2f%n",
                        e.category, e.description, e.amount);
            }
        } else {
            System.out.println("\n📋 No expenses recorded.");
        }

        System.out.println("------------------------------------------");

        System.out.printf("Total Expenses:    ₱%,.2f%n", totalExpenses);
        System.out.printf("Remaining Balance: ₱%,.2f%n", balance);
        System.out.println("Budget Status: " + status);

        if (balance < 0) {
            System.out.printf("⚠ WARNING: You have exceeded your allowance by ₱%.2f%n",
                    Math.abs(balance));
        }

        // Display Savings Goal
        checkSavingsGoal(balance, savingsGoal);
        System.out.println("==========================================\n");
    }
}

