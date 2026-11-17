package observer;

/**
 * The Observer in the Observer pattern.
 * The order calls update() on every observer after each event.
 */
public interface OrderObserver {
    void update(OrderEvent event);
}
