import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private Scanner input;

    public ConsoleUI(Scanner scanner) {
        this.input = scanner;
    }

    public String readNonEmptyText(String prompt) {
        String value;
        while (true) {
            System.out.print(prompt);
            value = input.nextLine().trim();
            if (!value.isEmpty()) {
                break;
            }
            System.out.println("❌ Cannot be blank!");
        }
        return value;
    }

    public double readPositiveNumber(String prompt) {
        double value;
        while (true) {
            try {
                System.out.print(prompt);
                value = Double.parseDouble(input.nextLine().trim());
                if (value > 0) {
                    break;
                }
                System.out.println("❌ Amount must be greater than 0!");
            } catch (NumberFormatException e) {
                System.out.println("❌ Enter a valid number!");
            }
        }
        return value;
    }

    public boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String ans = input.nextLine().trim().toLowerCase();
            if (ans.equals("yes") || ans.equals("y")) {
                return true;
            }
            if (ans.equals("no") || ans.equals("n")) {
                return false;
            }
            System.out.println("❌ Please answer yes or no!");
        }
    }

    public String selectCategory() {
        while (true) {
            System.out.println("\n📂 Choose a Category:");
            System.out.println("1 - 🍔 Food & Meals");
            System.out.println("2 - 🚌 Transportation");
            System.out.println("3 - 📚 School Supplies");
            System.out.println("4 - 🛍️ Personal Items");
            System.out.println("5 - 📝 Other");
            String choice = input.nextLine().trim();
            switch (choice) {
                case "1":
                    return "🍔 Food & Meals";
                case "2":
                    return "🚌 Transportation";
                case "3":
                    return "📚 School Supplies";
                case "4":
                    return "🛍️ Personal Items";
                case "5":
                    return "📝 Other";
                default:
                    System.out.println("❌ Choose from 1 to 5!");
            }
        }
    }

    public void editExpenseMenu(ExpenseService service) {
        List<Expense> expenses = service.getAllExpenses();

        if (expenses.isEmpty()) {
            System.out.println("\nNo expenses available to edit.");
            return;
        }

        while (readYesNo("\nWould you like to edit an expense? (yes/no): ")) {
            System.out.println("\n========== EDIT EXPENSE ==========");

            List<Expense> list = service.getAllExpenses();
            for (int i = 0; i < list.size(); i++) {
                Expense e = list.get(i);
                System.out.printf("%d. %s | %s - ₱%,.2f%n",
                        i + 1, e.getCategory(), e.getDescription(), e.getAmount());
            }
            System.out.println("0. Cancel Editing");

            int choice;
            while (true) {
                try {
                    System.out.print("Choose expense number (1-" + list.size() + ") or enter 0 to cancel: ");
                    choice = Integer.parseInt(input.nextLine().trim());
                    if (choice >= 0 && choice <= list.size()) {
                        break;
                    }
                    System.out.println("❌ Please enter a valid number.");
                } catch (NumberFormatException e) {
                    System.out.println("❌ Please enter a valid number.");
                }
            }

            if (choice == 0) {
                System.out.println("Editing cancelled.");
                continue;
            }

            int index = choice - 1;
            Expense selected = service.getExpenseByIndex(index);

            System.out.println("\nSelected Expense: " + selected.getDescription());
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
                    if (option >= 1 && option <= 4) {
                        break;
                    }
                    System.out.println("❌ Please enter a number from 1 to 4.");
                } catch (NumberFormatException e) {
                    System.out.println("❌ Please enter a valid number.");
                }
            }

            switch (option) {
                case 1:
                    selected.setCategory(selectCategory());
                    System.out.println("✅ Expense category updated!");
                    break;
                case 2:
                    selected.setDescription(readNonEmptyText("Enter New Description: "));
                    System.out.println("✅ Expense description updated!");
                    break;
                case 3:
                    selected.setAmount(readPositiveNumber("Enter New Expense Amount: ₱"));
                    System.out.println("✅ Expense amount updated!");
                    break;
                case 4:
                    System.out.println("Editing cancelled.");
                    break;
            }
        }
    }

    public void printSummary(String name, double allowance, ExpenseService service, double savingsGoal) {
        double totalExp = service.getTotalExpenses();
        double balance = service.getRemainingBalance(allowance);
        String status = service.getBudgetStatus(allowance);

        System.out.println("\n========== SUMMARY: " + name.toUpperCase() + " ==========");
        System.out.printf("Total Allowance: ₱%,.2f%n", allowance);

        List<Expense> expenses = service.getAllExpenses();
        if (expenses.isEmpty()) {
            System.out.println("\n📋 No expenses recorded.");
        } else {
            System.out.println("\n📋 EXPENSES:");
            for (Expense e : expenses) {
                System.out.printf("  %s | %s - ₱%,.2f%n", e.getCategory(), e.getDescription(), e.getAmount());
            }
        }

        System.out.println("------------------------------------------");
        System.out.printf("Total Expenses:    ₱%,.2f%n", totalExp);
        System.out.printf("Remaining Balance: ₱%,.2f%n", balance);
        System.out.println("Budget Status: " + status);

        System.out.println("\n========== SAVINGS GOAL ==========");
        System.out.printf("Savings Goal:      ₱%,.2f%n", savingsGoal);
        System.out.printf("Current Balance:   ₱%,.2f%n", balance);

        if (balance >= savingsGoal) {
            System.out.println("🎉 Congratulations! You reached your savings goal!");
        } else {
            System.out.printf("Amount Still Needed: ₱%,.2f%n", savingsGoal - balance);
        }
        System.out.println("==========================================\n");
    }
}
