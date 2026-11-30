package com.delington.strategy.solution;

public class FreightShipping implements ShippingMethod {

    @Override
    public double calculateCost(double weightKg, double distanceKm) {
        return weightKg * 2;
    }
}
