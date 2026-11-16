package payment;

public interface PaymentMethod {
    PaymentResult pay(double amount);
}
