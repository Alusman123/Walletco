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

                printSummary(studentName, allowance, expenses);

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
                if (value > 0) break;
                System.out.println("❌ Amount must be greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number.");
            }
        }
        return value;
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

            return switch (choice) {
                case "1" -> "🍔 Food & Meals";
                case "2" -> "🚌 Transportation";
                case "3" -> "📚 School Supplies";
                case "4" -> "🛍️ Personal Items";
                case "5" -> "📝 Other";
                default -> {
                    System.out.println("❌ Please enter a number from 1 to 5");
                    yield null;
                }
            };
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
            System.out.println("✅ Expense Saved: " + category + " | " + desc + " - ₱" + String.format("%.2f", amount));
        }
        return expenseList;
    }

    private static void printSummary(String name, double allowance, List<Expense> expenses) {
        double totalExpenses = 0;
        for (Expense e : expenses) {
            totalExpenses += e.amount;
        }
        double balance = allowance - totalExpenses;
      String status = "";
      if (balance > 0) {
        status = "within budget";
      } else if (balance == 0){
        status = "exact budget";
      } else {
        status = "over budget";
      }

        System.out.println("\n========== SUMMARY: " + name.toUpperCase() + " ==========");
        System.out.printf("Total Allowance:   ₱%,.2f%n", allowance);

        if (!expenses.isEmpty()) {
            System.out.println("\n📋 EXPENSES:");
            for (Expense e : expenses) {
                System.out.printf("  %s | %s - ₱%,.2f%n", e.category, e.description, e.amount);
            }
        } else {
            System.out.println("\n📋 No expenses recorded.");
        }

        System.out.println("------------------------------------------");
        System.out.printf("Total Expenses:    ₱%,.2f%n", totalExpenses);
        System.out.printf("Remaining Balance: ₱%,.2f%n", balance);
        System.out.println("budget status: " + status);
        if (balance < 0) {
        	System.out.printf("!WARNING!: you have exceeded your allowance by ₱%.2f%n " , Math.abs(balance)); }
        System.out.println("==========================================\n");
    }
}
