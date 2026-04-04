package ExpenseTracker.src.user;

import ExpenseTracker.src.manager.ExpenseManager;

public class User {
    private String name;
    private ExpenseManager manager;

    public User(String name) {
        this.name = name;
        this.manager = new ExpenseManager();
        //System.out.println("User name:"+name);
    }
    public String getName() {
    return name;
}

    public ExpenseManager getManager() {
        
        return manager;
    }
}