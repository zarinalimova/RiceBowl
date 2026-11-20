package observer;

public class KitchenDisplay implements OrderObserver {
    @Override
    public void update(OrderEvent event) {
        if (event == null || event.getType() != EventType.ORDER_PLACED) {
            return;
        }
        System.out.println("===== KITCHEN TICKET =====");
        System.out.println(event.getBowlDescription());
        System.out.println("==========================");
        System.out.println();
    }
}
