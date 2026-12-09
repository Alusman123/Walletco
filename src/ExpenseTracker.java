import java.util.Locale;
import java.util.Scanner;

public class ExpenseTracker {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);

        while (true) {
            System.out.println("=====================================");
            System.out.println("   STUDENT ALLOWANCE & EXPENSE TRACKER");
            System.out.println("=====================================");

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

    private static double readExpenses(Scanner input) {
        double totalExpenses = 0;
        while (true) {
            if (!readYesNo(input, "\nAdd an Expense? (yes/no): ")) break;

            System.out.print("Enter Expense Description: ");
            String desc = input.nextLine().trim();
            double amount = readPositiveNumber(input, "Enter Expense Amount: ₱");

            totalExpenses += amount;
            System.out.println("✅ Expense Saved: " + desc + " - ₱" + String.format("%.2f", amount));
        }
        return totalExpenses;
    }

    private static void printSummary(String name, double allowance, double expenses) {
        double balance = allowance - expenses;
        
        String status = "";
          if (balance > 0) {
        	  status = "within budget";
          } else if (balance == 0) {
        	  status = "exact budget";
          } else if (balance < 0 ) {
        	  status = "over budget";
          }
          
        System.out.println("\n========== SUMMARY: " + name.toUpperCase() + " ==========");
        System.out.printf("Total Allowance:   ₱%,.2f%n", allowance);
        System.out.printf("Total Expenses:    ₱%,.2f%n", expenses);
        System.out.printf("Remaining Balance: ₱%,.2f%n", balance);
        System.out.println("Budget status: " + status);
        System.out.println("==========================================\n");
    }
}
