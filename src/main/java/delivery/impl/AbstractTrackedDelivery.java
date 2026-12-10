package delivery.impl;

import delivery.api.DeliveryMethod;
import delivery.api.Trackable;
import delivery.model.Order;

// Спільна поведінка реалізацій із відстеженням винесена в абстрактний клас без дублювання
public abstract class AbstractTrackedDelivery implements DeliveryMethod, Trackable {

    private final String trackingPrefix;

    protected AbstractTrackedDelivery(String trackingPrefix) {
        this.trackingPrefix = trackingPrefix;
    }

    @Override
    public String generateTrackingNumber(Order order) {
        return trackingPrefix + "-" + order.getOrderId();
    }

    @Override
    public String getTrackingStatus(Order order) {
        return "Трек-номер " + generateTrackingNumber(order)
                + " -> в дорозі до '" + order.getDestination() + "' (" + getMethodName() + ")";
    }

    @Override
    public String deliver(Order order) {
        String trackingNumber = generateTrackingNumber(order);
        return executeDelivery(order, trackingNumber);
    }

    protected abstract String executeDelivery(Order order, String trackingNumber);
}