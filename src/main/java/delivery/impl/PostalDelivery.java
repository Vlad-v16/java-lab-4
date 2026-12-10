package delivery.impl;

import delivery.model.Order;

public class PostalDelivery extends AbstractTrackedDelivery {

    public PostalDelivery() {
        super("POST");
    }

    @Override
    public String getMethodName() {
        return "Поштова доставка";
    }

    @Override
    protected String executeDelivery(Order order, String trackingNumber) {
        return "Поштове відправлення #" + order.getOrderId()
                + " прямує до відділення '" + order.getDestination() + "' (трек: " + trackingNumber + ")";
    }
}