package payment;

import java.util.Locale;

public class CardPayment implements PaymentMethod {
    private final String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public PaymentResult pay(double amount) {
        if (!isValidFormat()) {
            return new PaymentResult(false, "Invalid card number. Please enter 16 digits.");
        }
        return new PaymentResult(true,
                "Card payment of $" + String.format(Locale.US, "%.2f", amount) + " accepted.");
    }

    private boolean isValidFormat() {
        if (cardNumber == null) {
            return false;
        }
        return cardNumber.replace(" ", "").matches("[0-9]{16}");
    }
}
