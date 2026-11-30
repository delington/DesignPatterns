package com.delington.strategy.solution;

public class DroneShipping implements ShippingMethod {

    @Override
    public double calculateCost(double weightKg, double distanceKm) {
        if (weightKg > 2) {
            throw new IllegalArgumentException("Too heavy for drone");
        }

        return 20 + distanceKm * 0.3;
    }
}
