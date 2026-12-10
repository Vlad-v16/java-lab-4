package delivery.impl;

import delivery.model.Order;

public class CourierDelivery extends AbstractTrackedDelivery {

    public CourierDelivery() {
        super("CUR");
    }

    @Override
    public String getMethodName() {
        return "Кур'єрська доставка";
    }

    @Override
    protected String executeDelivery(Order order, String trackingNumber) {
        return "Кур'єр доставляє замовлення #" + order.getOrderId()
                + " за адресою '" + order.getDestination() + "' (трек: " + trackingNumber + ")";
    }
}