package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivers with DHL; the tracking note starts with "DHL". */
public class DhlDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        return "DHL express: " + items.size() + " item(s) on the way";
    }
}
