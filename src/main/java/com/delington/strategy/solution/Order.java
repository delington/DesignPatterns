package com.delington.strategy.solution;

import java.util.Objects;

public class Order {

    private double weight;
    private double distance;
    private ShippingMethod shipping;

    public Order(double weight, double distance, ShippingMethod shipping) {
        this.weight = weight;
        this.distance = distance;
        setShipping(shipping);
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public ShippingMethod getShipping() {
        return shipping;
    }

    public void setShipping(ShippingMethod shipping) {
        this.shipping = Objects.requireNonNull(shipping, "shipping must not be null");
    }

    public double shippingCost() {
        return shipping.calculateCost(weight, distance);
    }

}
