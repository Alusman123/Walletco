import java.util.Scanner;

public class ExpenseTracker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean keepTracking = true;

        while (keepTracking) {
            System.out.println("=====================================");
            System.out.println("   STUDENT ALLOWANCE & EXPENSE TRACKER");
            System.out.println("=====================================");
            
            System.out.print("Enter Student Name: ");
            String studentName = input.nextLine();
            
            System.out.print("Enter Allowance Amount: ₱");
            double allowance = input.nextDouble();
            
            double totalExpenses = 0;
            boolean addMoreExpenses = true;
            input.nextLine(); // clear newline

            while (addMoreExpenses) {
                System.out.print("\nAdd an Expense? (yes/no): ");
                String choice = input.nextLine().trim().toLowerCase();

                if (choice.equals("yes") || choice.equals("y")) {
                    System.out.print("Enter Expense Description: ");
                    String description = input.nextLine();
                    
                    System.out.print("Enter Expense Amount: ₱");
                    double amount = input.nextDouble();
                    
                    totalExpenses += amount;
                    System.out.println("✅ Expense Saved: " + description + " - ₱" + amount);
                    input.nextLine();
                } else {
                    addMoreExpenses = false;
                }
            }

            double remainingBalance = allowance - totalExpenses;
            
            System.out.println("\n========== SUMMARY: " + studentName + " ==========");
            System.out.printf("Total Allowance:   ₱%,.2f\n", allowance);
            System.out.printf("Total Expenses:    ₱%,.2f\n", totalExpenses);
            System.out.printf("Remaining Balance: ₱%,.2f\n", remainingBalance);
            System.out.println("==========================================\n");

            System.out.print("Track Again? (yes/no): ");
            String again = input.nextLine().trim().toLowerCase();
            
            if (again.equals("no") || again.equals("n")) {
                keepTracking = false;
                System.out.println("Thank you for using the Expense Tracker!");
            }
            System.out.println("\n");
        }
        input.close();
    }
}
