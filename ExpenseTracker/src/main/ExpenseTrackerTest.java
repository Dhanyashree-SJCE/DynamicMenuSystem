package ExpenseTracker.src.main;

import java.util.Date;

import ExpenseTracker.src.category.Category;
import ExpenseTracker.src.manager.ExpenseManager;
//import ExpenseTracker.src.model.Expense;
import ExpenseTracker.src.model.FoodExpense;
import ExpenseTracker.src.model.TravelExpense;
import ExpenseTracker.src.payment.PaymentMethod;
import ExpenseTracker.src.user.User;

public class ExpenseTrackerTest {
    public static void main(String[] args) {
     try {
            User user = new User("ShreeRam");
            System.out.println("User: " + user.getName());
            ExpenseManager manager = user.getManager();
            Category food = new Category("Food");
            Category travel = new Category("Travel");
            PaymentMethod cash = new PaymentMethod("Cash");
            PaymentMethod card = new PaymentMethod("Card");

            // Adding expenses
            manager.addExpense(new FoodExpense("Lunch", 200, new Date(), food, cash, "Hotel"));
            manager.addExpense(new TravelExpense("Bus", 100, new Date(), travel, card, "College"));

            // Invalid example (to test exception)
            // manager.addExpense(new FoodExpense("Dinner", -50, new Date(), food, cash, "Hotel"));

            System.out.println("Expenses:");
            manager.listExpenses();

            System.out.println("Total: " + manager.getTotal());

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
