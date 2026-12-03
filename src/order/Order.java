package order;

import model.Bowl;
import observer.EventType;
import observer.OrderEvent;
import observer.OrderObserver;
import payment.PaymentMethod;
import payment.PaymentResult;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Order {
    private OrderStatus status = OrderStatus.DRAFT;
    private Bowl bowl = null;
    private final List<OrderObserver> observers = new ArrayList<>();
    private final Deque<Bowl> history = new ArrayDeque<>();

    public OrderStatus getStatus() {
        return status;
    }

    public Bowl getBowl() {
        return bowl;
    }

    public void addObserver(OrderObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    public boolean chooseBowl(Bowl bowl) {
        if (status != OrderStatus.DRAFT) {
            return false;
        }
        if (bowl == null) {
            return false;
        }
        history.clear();
        this.bowl = bowl;
        notifyObservers(EventType.BOWL_CHOSEN, "You chose " + bowl.getDescription() + ".");
        return true;
    }

    public boolean applyCustomization(Bowl customized) {
        if (status != OrderStatus.DRAFT) {
            return false;
        }
        if (customized == null || bowl == null) {
            return false;
        }
        history.push(bowl);
        this.bowl = customized;
        notifyObservers(EventType.CUSTOMIZATION_APPLIED, "Your bowl has been updated.");
        return true;
    }

    public boolean undoLast() {
        if (status != OrderStatus.DRAFT) {
            return false;
        }
        if (history.isEmpty()) {
            return false;
        }
        bowl = history.pop();
        notifyObservers(EventType.CUSTOMIZATION_UNDONE, "Your last change has been undone.");
        return true;
    }

    public PaymentResult confirm(PaymentMethod method) {
        if (method == null) {
            return new PaymentResult(false, "No payment method was selected.");
        }
        if (status != OrderStatus.DRAFT) {
            return new PaymentResult(false, "This order can no longer be changed.");
        }
        if (bowl == null) {
            return new PaymentResult(false, "Please choose a bowl first.");
        }
        PaymentResult result;
        try {
            result = method.pay(bowl.getPrice());
        } catch (RuntimeException e) {
            result = null;
        }
        if (result == null) {
            return new PaymentResult(false, "Sorry, the payment could not be completed.");
        }
        if (result.isSuccess()) {
            status = OrderStatus.PLACED;
            notifyObservers(EventType.ORDER_PLACED, "Your order has been placed. Thank you!");
        }
        return result;
    }

    public boolean cancel() {
        if (status != OrderStatus.DRAFT) {
            return false;
        }
        status = OrderStatus.CANCELLED;
        notifyObservers(EventType.ORDER_CANCELLED, "Your order has been cancelled.");
        return true;
    }

    private void notifyObservers(EventType type, String message) {
        String description = "No bowl chosen yet";
        double price = 0.0;
        if (bowl != null) {
            description = bowl.getDescription();
            price = bowl.getPrice();
        }
        OrderEvent event = new OrderEvent(type, message, description, price);
        for (OrderObserver observer : new ArrayList<>(observers)) {
            observer.update(event);
        }
    }
}
