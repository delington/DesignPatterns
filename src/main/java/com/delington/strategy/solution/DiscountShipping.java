package com.delington.strategy.solution;

import java.util.Objects;

public class DiscountShipping implements ShippingMethod {

    private final ShippingMethod shippingMethod;
    private final double priceFactor;

    public DiscountShipping(ShippingMethod shippingMethod, double priceFactor) {
        this.shippingMethod = Objects.requireNonNull(shippingMethod, "shipping method must not be null");
        this.priceFactor = priceFactor;
    }

    @Override
    public double calculateCost(double weightKg, double distanceKm) {
        return  shippingMethod.calculateCost(weightKg, distanceKm) * priceFactor;
    }
}
