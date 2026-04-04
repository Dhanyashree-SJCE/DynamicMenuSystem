package ExpenseTracker.src.payment;

public class PaymentMethod {
    private String type;

    public PaymentMethod(String type) {
        this.type = type;
    }

    public String getType() { return type; }
}