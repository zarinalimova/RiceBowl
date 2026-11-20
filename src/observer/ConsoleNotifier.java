package observer;

import java.util.Locale;

public class ConsoleNotifier implements OrderObserver {
    @Override
    public void update(OrderEvent event) {
        if (event == null) {
            return;
        }
        System.out.println("[Notification] " + event.getMessage());
        System.out.println("  Your bowl: " + event.getBowlDescription());
        System.out.println("  Total: $" + String.format(Locale.US, "%.2f", event.getTotalPrice()));
        System.out.println();
    }
}
