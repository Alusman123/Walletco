import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ConsoleUI ui = new ConsoleUI(scanner);

            while (true) {
                System.out.println("=====================================");
                System.out.println("   STUDENT ALLOWANCE & EXPENSE TRACKER");
                System.out.println("=====================================");

                String name = ui.readNonEmptyText("Enter Student Name: ");
                double allowance = ui.readPositiveNumber("Enter Allowance Amount: ₱");

                ExpenseService service = new ExpenseService();

                while (ui.readYesNo("\nAdd an Expense? (yes/no): ")) {
                    String category = ui.selectCategory();
                    String desc = ui.readNonEmptyText("Enter Expense Description: ");
                    double amount = ui.readPositiveNumber("Enter Expense Amount: ₱");
                    service.addExpense(new Expense(category, desc, amount));
                }

                ui.editExpenseMenu(service);

                double savingsGoal = ui.readPositiveNumber("\nEnter Your Savings Goal: ₱");
                ui.printSummary(name, allowance, service, savingsGoal);

                if (!ui.readYesNo("Track Again? (yes/no): ")) {
                    System.out.println("Thank you for using the Expense Tracker!");
                    break;
                }
                System.out.println();
            }
        }
    }
}
