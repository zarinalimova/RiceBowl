package order;

import model.Bowl;

public class Order {
    private OrderStatus status = OrderStatus.DRAFT;
    private Bowl bowl = null;

    public OrderStatus getStatus() {
        return status;
    }

    public Bowl getBowl() {
        return bowl;
    }
}
