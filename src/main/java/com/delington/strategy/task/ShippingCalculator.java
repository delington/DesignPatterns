package com.delington.strategy.task;

public class ShippingCalculator {
    public double calculate(String method, double weightKg, double distanceKm) {
        if (method.equals("STANDARD")) {
            return 5 + weightKg * 0.5;
        } else if (method.equals("EXPRESS")) {
            return 15 + weightKg * 0.8 + distanceKm * 0.1;
        } else if (method.equals("DRONE")) {
            if (weightKg > 2) throw new IllegalArgumentException("Too heavy for drone");
            return 20 + distanceKm * 0.3;
        }
        throw new IllegalArgumentException("Unknown shipping: " + method);
    }
}
