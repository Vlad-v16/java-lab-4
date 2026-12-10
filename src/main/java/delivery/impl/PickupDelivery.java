package delivery.impl;

import delivery.api.DeliveryMethod;
import delivery.model.Order;

// Реалізація БЕЗ Trackable: не містить порожніх чи заглушкових методів відстеження (ISP)
public class PickupDelivery implements DeliveryMethod {

    private final String pickupPoint;

    public PickupDelivery(String pickupPoint) {
        this.pickupPoint = pickupPoint;
    }

    @Override
    public String getMethodName() {
        return "Самовивіз";
    }

    @Override
    public String deliver(Order order) {
        return "Замовлення #" + order.getOrderId()
                + " готове до видачі у пункті самовивозу '" + pickupPoint + "'";
    }
}