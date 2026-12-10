package delivery.api;

import delivery.model.Order;

public interface DeliveryMethod {

    String getMethodName();

    String deliver(Order order);
}