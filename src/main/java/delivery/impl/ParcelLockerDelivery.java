package delivery.impl;

import delivery.model.Order;

// Нова реалізація для демонстрації OCP: додана без зміни жодного рядка в DeliveryService
public class ParcelLockerDelivery extends AbstractTrackedDelivery {

    public ParcelLockerDelivery() {
        super("LOCK");
    }

    @Override
    public String getMethodName() {
        return "Поштомат";
    }

    @Override
    protected String executeDelivery(Order order, String trackingNumber) {
        return "Замовлення #" + order.getOrderId()
                + " завантажено в поштомат '" + order.getDestination() + "' (трек: " + trackingNumber + ")";
    }
}