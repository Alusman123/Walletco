import java.util.ArrayList;
import java.util.List;

public class ExpenseService {
    private List<Expense> expenses;

    public ExpenseService() {
        expenses = new ArrayList<>();
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
    }

    public List<Expense> getAllExpenses() {
        return new ArrayList<>(expenses);
    }

    public Expense getExpenseByIndex(int index) {
        return expenses.get(index);
    }

    public void editExpense(int index, Expense updatedExpense) {
        expenses.set(index, updatedExpense);
    }

    public double getTotalExpenses() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        return total;
    }

    public double getRemainingBalance(double allowance) {
        return allowance - getTotalExpenses();
    }

    public String getBudgetStatus(double allowance) {
        double balance = getRemainingBalance(allowance);
        if (balance > 0) {
            return "within budget ✅";
        } else if (balance == 0) {
            return "exact budget ✅";
        } else {
            return "over budget ⚠️";
        }
    }
}
