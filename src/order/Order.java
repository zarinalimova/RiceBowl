package order;

import model.Bowl;
import observer.EventType;
import observer.OrderEvent;
import observer.OrderObserver;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private OrderStatus status = OrderStatus.DRAFT;
    private Bowl bowl = null;
    private final List<OrderObserver> observers = new ArrayList<>();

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
