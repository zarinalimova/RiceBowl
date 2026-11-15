package observer;

public class OrderEvent {
    private final EventType type;
    private final String message;
    private final String bowlDescription;
    private final double totalPrice;

    public OrderEvent(EventType type, String message, String bowlDescription, double totalPrice) {
        this.type = type;
        this.message = message;
        this.bowlDescription = bowlDescription;
        this.totalPrice = totalPrice;
    }

    public EventType getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public String getBowlDescription() {
        return bowlDescription;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}
