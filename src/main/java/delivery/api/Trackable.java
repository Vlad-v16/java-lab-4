package delivery.api;

import delivery.model.Order;

// Окремий інтерфейс додаткової можливості (ISP): реалізують лише способи доставки з відстеженням
public interface Trackable {

    String generateTrackingNumber(Order order);

    String getTrackingStatus(Order order);
}