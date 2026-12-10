package delivery.impl;

import delivery.api.CostCalculator;
import delivery.model.Order;

public class FlatRateCostCalculator implements CostCalculator {

    private final double flatFee;

    public FlatRateCostCalculator(double flatFee) {
        this.flatFee = flatFee;
    }

    @Override
    public String getTariffName() {
        return "Фіксований тариф";
    }

    @Override
    public double calculateCost(Order order) {
        return flatFee;
    }
}