package delivery.impl;

import delivery.api.CostCalculator;
import delivery.model.Order;

public class DistanceBasedCostCalculator implements CostCalculator {

    private final double baseFee;
    private final double ratePerKm;

    public DistanceBasedCostCalculator(double baseFee, double ratePerKm) {
        this.baseFee = baseFee;
        this.ratePerKm = ratePerKm;
    }

    @Override
    public String getTariffName() {
        return "Тариф за відстанню";
    }

    @Override
    public double calculateCost(Order order) {
        return baseFee + order.getDistanceKm() * ratePerKm;
    }
}