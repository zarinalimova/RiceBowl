package payment;

import java.util.Locale;

public class CashPayment implements PaymentMethod {
    private final double cashGiven;

    public CashPayment(double cashGiven) {
        this.cashGiven = cashGiven;
    }

    @Override
    public PaymentResult pay(double amount) {
        if (cashGiven < amount) {
            double missing = amount - cashGiven;
            return new PaymentResult(false,
                    "Not enough cash: $" + String.format(Locale.US, "%.2f", missing) + " more is needed.");
        }
        return new PaymentResult(true,
                "Cash payment accepted. Your change: $"
                        + String.format(Locale.US, "%.2f", calculateChange(amount)) + ".");
    }

    private double calculateChange(double amount) {
        return cashGiven - amount;
    }
}
