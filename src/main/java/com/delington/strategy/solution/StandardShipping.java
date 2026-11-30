package com.delington.strategy.solution;

public class StandardShipping implements ShippingMethod {

    @Override
    public double calculateCost(double weightKg, double distanceKm) {
        return 5 + weightKg * 0.5;
    }
}
