package com.delington.strategy.solution;

public class PickupShipping implements ShippingMethod {

    @Override
    public double calculateCost(double weightKg, double distanceKm) {
        return 0;
    }
}
