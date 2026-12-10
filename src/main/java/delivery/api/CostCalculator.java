package delivery.api;

import delivery.model.Order;

// Друга незалежна залежність сервісу (DIP): стратегія розрахунку вартості
public interface CostCalculator {

    String getTariffName();

    double calculateCost(Order order);
}