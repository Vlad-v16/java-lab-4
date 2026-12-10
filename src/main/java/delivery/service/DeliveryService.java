package delivery.service;

import delivery.api.CostCalculator;
import delivery.api.DeliveryMethod;
import delivery.model.Order;

import java.util.Locale;

// Центральний сервіс: залежить лише від абстракцій і не містить жодного new для залежностей
public class DeliveryService {

    private final DeliveryMethod deliveryMethod;
    private final CostCalculator costCalculator;

    public DeliveryService(DeliveryMethod deliveryMethod, CostCalculator costCalculator) {
        this.deliveryMethod = deliveryMethod;
        this.costCalculator = costCalculator;
    }

    public String processOrder(Order order) {
        String dispatchMessage = deliveryMethod.deliver(order);
        double cost = costCalculator.calculateCost(order);
        return "-> " + dispatchMessage
                + System.lineSeparator()
                + String.format(Locale.US, "-> Вартість (%s): %.2f грн", costCalculator.getTariffName(), cost);
    }
}