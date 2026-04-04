package ExpenseTracker.src.manager;

import ExpenseTracker.src.model.Expense;

public class ExpenseManager {
    private Expense[] expenses = new Expense[10];
    private int count = 0;

    public void addExpense(Expense expense) {
        if (count < expenses.length) {
            expenses[count] = expense;
            count++;
        } else {
            System.out.println("Storage full!");
        }
    }

    public void listExpenses() {
        for (int i = 0; i < count; i++) {
            expenses[i].displayDetails();
        }
    }

    public double getTotal() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += expenses[i].getAmount();
        }
        return total;
    }

    public double getTotalByCategory(String categoryName) {
        double total = 0;
        for (int i = 0; i < count; i++) {
            if (expenses[i].getCategory().getName().equalsIgnoreCase(categoryName)) {
                total += expenses[i].getAmount();
            }
        }
        return total;
    }
}