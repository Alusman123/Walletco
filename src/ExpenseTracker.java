import java.util.Locale;
import java.util.Scanner;

public class ExpenseTracker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            String studentName = readNonEmptyText(input, "Enter Student Name: ");
            double allowance = readPositiveNumber(input, "Enter Allowance Amount: ₱");

            double totalExpenses = readExpenses(input);

            printSummary(studentName, allowance, totalExpenses);

            if (!readYesNo(input, "Track Again? (yes/no): ")) {
                System.out.println("Thank you for using the Expense Tracker!");
                break;
            }

            System.out.println();
        }

        input.close();
    }

    private static String readNonEmptyText(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This value cannot be empty.");
        }
    }

    private static double readPositiveNumber(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);

            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                input.nextLine();

                if (value >= 0) {
                    return value;
                }

                System.out.println("Please enter a number of zero or greater.");
            } else {
                System.out.println("Please enter a valid number.");
                input.nextLine();
            }
        }
    }

    private static double readExpenses(Scanner input) {
        double totalExpenses = 0;

        while (readYesNo(input, "\nAdd an Expense? (yes/no): ")) {
            String description =
                    readNonEmptyText(input, "Enter Expense Description: ");
            double amount = readPositiveNumber(
                    input,
                    "Enter Expense Amount: ₱"
            );

            totalExpenses += amount;
            System.out.printf("✅ Expense Saved: %s - ₱%.2f%n", description, amount);
        }

        return totalExpenses;
    }

    private static boolean readYesNo(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = input.nextLine().trim().toLowerCase();

            if (answer.equals("yes") || answer.equals("y")) {
                return true;
            }

            if (answer.equals("no") || answer.equals("n")) {
                return false;
            }

            System.out.println("Please answer yes or no.");
        }
    }

    private static void printSummary(
            String studentName,
            double allowance,
            double totalExpenses
    ) {
        double remainingBalance = allowance - totalExpenses;

        System.out.println("\n========== SUMMARY: " + studentName + " ==========");
        System.out.printf(Locale.US, "Total Allowance:   ₱%,.2f%n", allowance);
        System.out.printf(Locale.US, "Total Expenses:    ₱%,.2f%n", totalExpenses);
        System.out.printf(
                Locale.US,
                "Remaining Balance: ₱%,.2f%n",
                remainingBalance
        );
        System.out.println("==========================================");
        System.out.println();
    }
}
