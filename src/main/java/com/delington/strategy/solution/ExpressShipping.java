package com.delington.strategy.solution;

public class ExpressShipping implements ShippingMethod {

    @Override
    public double calculateCost(double weightKg, double distanceKm) {
        return 15 + weightKg * 0.8 + distanceKm * 0.1;
    }
}
