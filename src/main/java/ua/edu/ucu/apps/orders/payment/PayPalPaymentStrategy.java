package ua.edu.ucu.apps.orders.payment;

/** TODO: accept any account that looks like an e-mail address; count what was charged. */
public class PayPalPaymentStrategy implements Payment {
    private final boolean valid;
    private double charged;

    public PayPalPaymentStrategy(String email) {
        this.valid = email != null && email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    }

    @Override
    public boolean pay(double amount) {
        if (!valid || amount <= 0) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }
}
