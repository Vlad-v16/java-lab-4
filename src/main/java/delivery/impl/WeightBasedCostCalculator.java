package delivery.impl;

import delivery.api.CostCalculator;
import delivery.model.Order;

public class WeightBasedCostCalculator implements CostCalculator {

    private final double baseFee;
    private final double ratePerKg;

    public WeightBasedCostCalculator(double baseFee, double ratePerKg) {
        this.baseFee = baseFee;
        this.ratePerKg = ratePerKg;
    }

    @Override
    public String getTariffName() {
        return "Тариф за вагою";
    }

    @Override
    public double calculateCost(Order order) {
        return baseFee + order.getWeightKg() * ratePerKg;
    }
}