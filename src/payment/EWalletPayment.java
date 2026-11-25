package payment;

import java.util.Locale;

public class EWalletPayment implements PaymentMethod {
    private final String confirmationCode;

    public EWalletPayment(String confirmationCode) {
        this.confirmationCode = confirmationCode;
    }

    @Override
    public PaymentResult pay(double amount) {
        if (!isCodeValid()) {
            return new PaymentResult(false, "Invalid confirmation code. Please enter 6 digits.");
        }
        return new PaymentResult(true,
                "E-wallet payment of $" + String.format(Locale.US, "%.2f", amount) + " confirmed.");
    }

    private boolean isCodeValid() {
        return confirmationCode != null && confirmationCode.matches("[0-9]{6}");
    }
}
