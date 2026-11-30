package com.delington.strategy.solution;

public interface ShippingMethod {
    double calculateCost(double weightKg, double distanceKm);
}
